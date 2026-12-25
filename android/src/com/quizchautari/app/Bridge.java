package com.quizchautari.app;
import android.content.*;
import android.os.Build;
import android.speech.tts.*;
import android.webkit.JavascriptInterface;
import java.util.*;
/** What the book may ask of the phone: share text, set the daily reminder, and read aloud. */
class Bridge implements TextToSpeech.OnInitListener{
 final Main a;TextToSpeech t;volatile boolean ok;
 Bridge(Main m){a=m;try{t=new TextToSpeech(m,this);}catch(Exception e){}}
 void js(final String s){a.runOnUiThread(new Runnable(){public void run(){if(a.w!=null)a.w.evaluateJavascript(s,null);}});}
 public void onInit(int s){ok=s==TextToSpeech.SUCCESS&&t!=null;if(!ok)return;t.setSpeechRate(.9f);t.setOnUtteranceProgressListener(new UtteranceProgressListener(){public void onStart(String i){}public void onDone(String i){js("window.quizSpoken&&quizSpoken()");}public void onError(String i){js("window.quizSpoken&&quizSpoken()");}});js("window.quizVoices&&quizVoices()");}
 Locale loc(String l){String[][] c=l.equals("ne")?new String[][]{{"ne","NP"},{"hi","IN"}}:new String[][]{{"en","US"}};if(ok)for(String[] x:c){Locale o=new Locale(x[0],x[1]);try{if(t.isLanguageAvailable(o)>=TextToSpeech.LANG_AVAILABLE)return o;}catch(Exception e){}}return null;}
 @JavascriptInterface public String voice(String l){Locale o=loc(l);return o==null?"":o.getLanguage();}
 @JavascriptInterface public boolean speak(String s,String l){Locale o=loc(l);if(o==null)return false;t.setLanguage(o);return t.speak(s.length()>3900?s.substring(0,3900):s,TextToSpeech.QUEUE_FLUSH,null,"q")==TextToSpeech.SUCCESS;}
 @JavascriptInterface public void stop(){if(ok)t.stop();}
 @JavascriptInterface public void share(final String s){a.runOnUiThread(new Runnable(){public void run(){Intent i=new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT,s);try{a.startActivity(Intent.createChooser(i,null));}catch(ActivityNotFoundException e){}}});}
 @JavascriptInterface public void remind(int h,int m,String x,String y){Remind.p(a).edit().putInt("h",h).putInt("m",m).putString("t",x).putString("x",y).apply();Remind.plan(a);if(h>=0&&Build.VERSION.SDK_INT>=33)a.runOnUiThread(new Runnable(){public void run(){String n="android.permission.POST_NOTIFICATIONS";if(a.checkSelfPermission(n)!=0)a.requestPermissions(new String[]{n},7);}});}
 @JavascriptInterface public void save(final String n,final String t){a.runOnUiThread(new Runnable(){public void run(){a.out=t;try{a.startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("application/json").putExtra(Intent.EXTRA_TITLE,n),2);}catch(ActivityNotFoundException e){a.out=null;}}});}
 /** Opens the phone's own print screen for what the page shows in print. */
 @JavascriptInterface public void print(final String n){a.runOnUiThread(new Runnable(){public void run(){try{((android.print.PrintManager)a.getSystemService(Context.PRINT_SERVICE)).print(n,a.w.createPrintDocumentAdapter(n),new android.print.PrintAttributes.Builder().setMediaSize(android.print.PrintAttributes.MediaSize.ISO_A4).build());}catch(Exception e){}}});}
 /** Keeps a certificate in Pictures and offers to share it; older phones choose a place for the file. */
 @JavascriptInterface public void image(final String b,final String n){final byte[] d=android.util.Base64.decode(b,0);a.runOnUiThread(new Runnable(){public void run(){if(Build.VERSION.SDK_INT>=29)try{ContentValues v=new ContentValues();v.put("_display_name",n);v.put("mime_type","image/png");v.put("relative_path","Pictures/Quizmandu");android.net.Uri u=a.getContentResolver().insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI,v);java.io.OutputStream o=a.getContentResolver().openOutputStream(u);o.write(d);o.close();a.startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND).setType("image/png").putExtra(Intent.EXTRA_STREAM,u).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION),null));return;}catch(Exception e){}
  a.bin=d;try{a.startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("image/png").putExtra(Intent.EXTRA_TITLE,n),3);}catch(ActivityNotFoundException e){a.bin=null;}}});}
 @JavascriptInterface public void done(String d){Remind.p(a).edit().putString("done",d).apply();}
}
