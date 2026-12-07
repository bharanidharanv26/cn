
set ns [new Simulator]
set tr [open sliding.tr w]
$ns trace-all $tr
set cw [open cwnd.tr w]

set n0 [$ns node]
set n1 [$ns node]
$ns duplex-link $n0 $n1 1Mb 10ms DropTail

set tcp [new Agent/TCP]
$ns attach-agent $n0 $tcp
set sink [new Agent/TCPSink]
$ns attach-agent $n1 $sink
$ns connect $tcp $sink

set ftp [new Application/FTP]
$ftp attach-agent $tcp
$ns at 0.1 "$ftp start"
$ns at 4.0 "$ftp stop"

proc record {} {
    global ns tcp cw
    puts $cw "[$ns now] [$tcp set cwnd_]"
    $ns at [expr [$ns now]+0.1] "record"
}

$ns at 0.0 "record"

proc finish {} {
    global ns tr cw
    $ns flush-trace
    close $tr
    close $cw
    puts "Simulation finished"
    exit 0
}

$ns at 5.0 "finish"
$ns run
