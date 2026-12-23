package com.quizchautari.app;
import android.app.*;
import android.content.*;
import android.os.Build;
import java.util.*;
/** One friendly notification a day, at the time the reader chose. It stays quiet once that day's journey is done. */
public class Remind extends BroadcastReceiver{
 static SharedPreferences p(Context c){return c.getSharedPreferences("remind",0);}
 static String day(){Calendar t=Calendar.getInstance();return String.format(Locale.US,"%d-%02d-%02d",t.get(Calendar.YEAR),t.get(Calendar.MONTH)+1,t.get(Calendar.DAY_OF_MONTH));}
 static void plan(Context c){SharedPreferences p=p(c);int h=p.getInt("h",-1);AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);PendingIntent i=PendingIntent.getBroadcast(c,1,new Intent(c,Remind.class),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);a.cancel(i);if(h<0)return;
  Calendar t=Calendar.getInstance();t.set(Calendar.HOUR_OF_DAY,h);t.set(Calendar.MINUTE,p.getInt("m",0));t.set(Calendar.SECOND,0);if(t.getTimeInMillis()<=System.currentTimeMillis()+5000)t.add(Calendar.DAY_OF_MONTH,1);a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,t.getTimeInMillis(),i);}
 @Override public void onReceive(Context c,Intent in){SharedPreferences p=p(c);if(in.getAction()==null&&p.getInt("h",-1)>=0&&!day().equals(p.getString("done","")))show(c,p);plan(c);}
 static void show(Context c,SharedPreferences p){NotificationManager n=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);Notification.Builder b=new Notification.Builder(c);
  if(Build.VERSION.SDK_INT>=26)try{Class<?> k=Class.forName("android.app.NotificationChannel");Object ch=k.getConstructor(String.class,CharSequence.class,int.class).newInstance("daily","Daily reminder",3);NotificationManager.class.getMethod("createNotificationChannel",k).invoke(n,ch);b=Notification.Builder.class.getConstructor(Context.class,String.class).newInstance(c,"daily");}catch(Exception e){return;}
  String x=p.getString("x","");b.setSmallIcon(R.drawable.ic_n).setColor(0xff1f6647).setContentTitle(p.getString("t","Quiz Chautari")).setContentText(x).setStyle(new Notification.BigTextStyle().bigText(x)).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(c,2,new Intent(c,Main.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE));
  try{n.notify(1,b.build());}catch(SecurityException e){}}
}
