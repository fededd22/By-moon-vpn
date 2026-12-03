package com.moon.vpn;

import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    private static final int VPN_REQUEST = 7001;
    private TextView status;
    private Button connect;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(12, 22, 39));
        getWindow().setNavigationBarColor(Color.rgb(12, 22, 39));

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(28, 60, 28, 28);
        page.setBackgroundColor(Color.rgb(12, 22, 39));

        TextView brand = new TextView(this);
        brand.setText("☾  BY MOON VPN");
        brand.setTextColor(Color.WHITE);
        brand.setTextSize(28);
        brand.setGravity(Gravity.CENTER);
        page.addView(brand, matchWrap());

        TextView sub = new TextView(this);
        sub.setText("POWERED BY MOON");
        sub.setTextColor(Color.rgb(130, 160, 195));
        sub.setTextSize(12);
        sub.setGravity(Gravity.CENTER);
        page.addView(sub, matchWrap());

        TextView profile = new TextView(this);
        profile.setText("عرض يوتيوب");
        profile.setTextColor(Color.WHITE);
        profile.setTextSize(23);
        profile.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams pp = matchWrap();
        pp.topMargin = 90;
        page.addView(profile, pp);

        status = new TextView(this);
        status.setText("غير متصل");
        status.setTextColor(Color.rgb(160, 180, 205));
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams sp = matchWrap();
        sp.topMargin = 18;
        page.addView(status, sp);

        connect = new Button(this);
        connect.setText("اتصال");
        connect.setTextSize(18);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 58);
        cp.topMargin = 36;
        page.addView(connect, cp);

        TextView note = new TextView(this);
        note.setText("إصدار تجريبي للواجهة — محرك النفق غير مضمّن بعد");
        note.setTextColor(Color.rgb(130, 150, 175));
        note.setTextSize(12);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams np = matchWrap();
        np.topMargin = 35;
        page.addView(note, np);

        connect.setOnClickListener(v -> requestConnection());
        setContentView(page);
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private void requestConnection() {
        // Do not claim connected: this source package deliberately has no
        // Trojan/Xray data-plane engine yet.
        Intent prep = VpnService.prepare(this);
        if (prep != null) startActivityForResult(prep, VPN_REQUEST);
        else showEngineNotice();
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == VPN_REQUEST && result == RESULT_OK) showEngineNotice();
    }

    private void showEngineNotice() {
        status.setText("المحرك غير مضمّن — لم يتم إنشاء اتصال");
        Toast.makeText(this,
            "يلزم دمج محرك Trojan/Xray المتوافق مع Android قبل الاتصال.",
            Toast.LENGTH_LONG).show();
    }
}
