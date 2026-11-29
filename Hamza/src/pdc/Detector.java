package pdc;
import java.net.URI;
import java.util.Locale;
public class Detector {
 public static final int[] WEIGHTS={2,3,2,2,1,2};
 public static int[] features(String url){
  URI u=URI.create(url); String h=u.getHost();
  if(h==null || !("http".equalsIgnoreCase(u.getScheme())||"https".equalsIgnoreCase(u.getScheme()))) throw new IllegalArgumentException("Invalid HTTP(S) URL");
  String s=url.toLowerCase(Locale.ROOT);
  return new int[]{url.length()>75?1:0,h.matches("[0-9]+(\\.[0-9]+){3}")?1:0,u.getUserInfo()!=null?1:0,s.matches(".*(verify|login|password|urgent|secure-account).* ".trim())?1:0,h.split("\\.").length>3?1:0,"http".equalsIgnoreCase(u.getScheme())?1:0};
 }
 public static int score(int[] f){int s=0;for(int i=0;i<6;i++)s+=f[i]*WEIGHTS[i];return s;}
 public static int[] cpu(int[] flat){int[] out=new int[flat.length/6];for(int i=0;i<out.length;i++)for(int j=0;j<6;j++)out[i]+=flat[i*6+j]*WEIGHTS[j];return out;}
 public static int analyze(String url){try{return score(features(url));}catch(IllegalArgumentException ex){return -1;}}
 public static int[] scan(java.util.List<String> urls, boolean parallel){java.util.stream.IntStream stream=java.util.stream.IntStream.range(0,urls.size());if(parallel)stream=stream.parallel();return stream.map(i->analyze(urls.get(i))).toArray();}
 public static String label(int score){return score>=4?"SUSPICIOUS":"LOW_RISK";}
}
