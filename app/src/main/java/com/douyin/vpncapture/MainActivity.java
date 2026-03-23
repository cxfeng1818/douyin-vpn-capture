package com.douyin.vpncapture;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import android.net.VpnService;

public class MainActivity extends Activity {
    
    private TextView statusView;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        statusView = new TextView(this);
        statusView.setText("VPN 支付链接捕获\n\n点击下方按钮启动");
        statusView.setPadding(50, 50, 50, 50);
        
        Button startBtn = new Button(this);
        startBtn.setText("启动 VPN");
        startBtn.setOnClickListener(v -> startVpn());
        
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.addView(statusView);
        layout.addView(startBtn);
        
        setContentView(layout);
    }
    
    private void startVpn() {
        Intent intent = VpnService.prepare(this);
        if (intent != null) {
            startActivityForResult(intent, 0);
        } else {
            onActivityResult(0, RESULT_OK, null);
        }
    }
    
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == RESULT_OK) {
            startService(new Intent(this, VpnCaptureService.class));
            statusView.setText("VPN 已启动\n正在监听支付链接...");
        }
    }
}
