package pdc;
public class MetricsSmoke {public static void main(String[] args){if(BenchmarkMetrics.speedup(100,25)!=4||BenchmarkMetrics.efficiency(4,8)!=0.5||!Double.isNaN(BenchmarkMetrics.speedup(100,0)))throw new AssertionError("Metrics");System.out.println("PASS metrics");}}
