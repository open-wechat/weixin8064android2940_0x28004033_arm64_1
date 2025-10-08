package zc4;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import java.util.HashSet;

/* loaded from: classes12.dex */
public interface a {
    void dealContentView(View view);

    void finish();

    int getForceOrientation();

    int getLayoutId();

    void importUIComponents(HashSet hashSet);

    void onActivityResult(int i16, int i17, Intent intent);

    boolean onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void onCreate(Bundle bundle);

    void onDestroy();

    boolean onKeyDown(int i16, KeyEvent keyEvent);

    void onNewIntent(Intent intent);

    void onPause();

    void onPostResume();

    void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr);

    void onResume();

    void onStart();

    void onStop();

    void onSwipeBackFinish();

    void onTrimMemory(int i16);

    boolean onUserLeaveHint();

    View provideCustomActivityContentView();
}
