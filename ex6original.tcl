set val(stop) 5.0

set ns [new Simulator]

set tracefile [open sliding.tr w]
$ns trace-all $tracefile

set cwndfile [open cwnd.tr w]

set n0 [$ns node]
set n1 [$ns node]

$ns duplex-link $n0 $n1 0.2Mb 200ms DropTail
$ns queue-limit $n0 $n1 10

set tcp1 [new Agent/TCP]
$tcp1 set windowInit_ 4
$tcp1 set maxcwnd_ 4
$tcp1 set packetSize_ 500

$ns attach-agent $n0 $tcp1

set sink2 [new Agent/TCPSink]
$ns attach-agent $n1 $sink2

$ns connect $tcp1 $sink2

set ftp0 [new Application/FTP]
$ftp0 attach-agent $tcp1

$ns at 0.1 "$ftp0 start"
$ns at 3.5 "$ftp0 stop"

proc record {} {
    global ns tcp1 cwndfile
    puts $cwndfile "[$ns now] [$tcp1 set cwnd_]"
    $ns at [expr [$ns now] + 0.1] "record"
}

$ns at 0.0 "record"

proc finish {} {
    global ns tracefile cwndfile
    $ns flush-trace
    close $tracefile
    close $cwndfile
    puts "Simulation finished."
    puts "Packet trace : sliding.tr"
    puts "Window log : cwnd.tr"
    exit 0
}

$ns at $val(stop) "finish"

$ns run