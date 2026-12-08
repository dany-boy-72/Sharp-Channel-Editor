package com.sharpy.diagnostic;
import android.app.Activity; import android.os.Bundle; import android.widget.*; import android.util.Log;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(32,32,32,32); TextView t=new TextView(this);t.setTextSize(20);t.setText("Sharp Stage 33\nRead-only library diagnostic\nNo channel operations performed.");l.addView(t);Button button=new Button(this);button.setText("Test native library");l.addView(button);setContentView(l);button.requestFocus();button.setOnClickListener(v->{String result;try{System.loadLibrary("com_mediatek_twoworlds_tv_jni");result="Library loaded successfully";}catch(Throwable e){result=e.toString();}Log.i("SharpDiagnostic",result);t.setText("Sharp Stage 33\n"+result);}); }
}
