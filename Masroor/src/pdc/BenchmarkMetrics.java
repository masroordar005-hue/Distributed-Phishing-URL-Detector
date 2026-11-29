package pdc;
public final class BenchmarkMetrics {
 private BenchmarkMetrics(){}
 public static double speedup(long baseline,long elapsed){return baseline>0&&elapsed>0?(double)baseline/elapsed:Double.NaN;}
 public static double efficiency(double speedup,int units){return units>0?speedup/units:Double.NaN;}
}
