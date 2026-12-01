package com.heman.calc;

import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (getBridge() != null && getBridge().getWebView() != null) {
                    getBridge().getWebView().evaluateJavascript(
                        "(function(){" +
                        "  var ov=document.getElementById('ov');" +
                        "  if(ov && ov.classList.contains('show')){ close(true); return 'closed'; }" +
                        "  var tr=document.getElementById('tour');" +
                        "  if(tr && tr.classList.contains('show')){ tourClose(true); return 'closed'; }" +
                        "  return 'exit';" +
                        "})()",
                        result -> {
                            if (!"\"closed\"".equals(result)) {
                                setEnabled(false);
                                getOnBackPressedDispatcher().onBackPressed();
                                setEnabled(true);
                            }
                        }
                    );
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                    setEnabled(true);
                }
            }
        });
    }
}
