package com.quizchautari.app;
import android.app.Activity;
import android.content.*;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import java.io.*;
/** Shows the quiz book, which is stored whole inside the app. The only thing it asks the internet is whether a newer version is out. */
public class Main extends Activity{
 static final String HOST="quizchautari.local";WebView w;Bridge br;ValueCallback<Uri[]> pick;String out;byte[] bin;
 static String mime(String p){return p.endsWith(".html")?"text/html":p.endsWith(".json")?"application/json":p.endsWith(".webp")?"image/webp":p.endsWith(".png")?"image/png":p.endsWith(".js")?"text/javascript":p.endsWith(".webmanifest")?"application/manifest+json":"application/octet-stream";}
 @Override protected void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);w.setBackgroundColor(0xff12397f);setContentView(w);WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setMediaPlaybackRequiresUserGesture(false);
  w.setWebViewClient(new WebViewClient(){
   @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){Uri u=r.getUrl();if(!HOST.equals(u.getHost()))return null;String p=u.getPath();p=p==null||p.equals("/")?"index.html":p.substring(1);try{String m=mime(p);return new WebResourceResponse(m,m.startsWith("image")?null:"utf-8",getAssets().open("www/"+p));}catch(IOException e){return new WebResourceResponse("text/plain","utf-8",404,"Not found",null,new ByteArrayInputStream(new byte[0]));}}
   @Override public boolean shouldOverrideUrlLoading(WebView v,String l){Uri u=Uri.parse(l);if(HOST.equals(u.getHost()))return false;try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(ActivityNotFoundException e){}return true;}});
  w.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> c,FileChooserParams f){if(pick!=null)pick.onReceiveValue(null);pick=c;try{startActivityForResult(f.createIntent(),1);}catch(ActivityNotFoundException e){pick=null;return false;}return true;}});
  br=new Bridge(this);w.addJavascriptInterface(br,"Quiz");Remind.plan(this);
  if(b==null||w.restoreState(b)==null)w.loadUrl("https://"+HOST+"/");}
 @Override protected void onActivityResult(int q,int r,Intent d){if(q==1&&pick!=null){pick.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(r,d));pick=null;}else if(q==2){String t=out;out=null;if(r==RESULT_OK&&d!=null&&d.getData()!=null&&t!=null)try{OutputStream o=getContentResolver().openOutputStream(d.getData());o.write(t.getBytes("UTF-8"));o.close();}catch(IOException e){}}else if(q==3){byte[] t=bin;bin=null;if(r==RESULT_OK&&d!=null&&d.getData()!=null&&t!=null)try{OutputStream o=getContentResolver().openOutputStream(d.getData());o.write(t);o.close();}catch(IOException e){}}else super.onActivityResult(q,r,d);}
 @Override protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);w.saveState(b);}
 @Override protected void onPause(){super.onPause();br.stop();w.onPause();}
 @Override protected void onResume(){super.onResume();w.onResume();}
 @Override protected void onDestroy(){if(br.t!=null)br.t.shutdown();super.onDestroy();}
 @Override public void onBackPressed(){if(w.canGoBack())w.goBack();else super.onBackPressed();}
}
