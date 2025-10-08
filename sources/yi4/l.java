package yi4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

@cv4.b
/* loaded from: classes4.dex */
public final class l extends w implements zi4.g {
    public void aa(zi4.f fVar, zi4.e eVar) {
        if (fVar == null) {
            return;
        }
        m2.j("MicroMsg.NativeDownloadAppManager", "downloadApp downloadAppId: " + fVar.f445103b, null);
        Intent intent = new Intent();
        Context context = fVar.f445102a;
        intent.setClassName(context, "com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI");
        intent.putExtra("download_app_id", fVar.f445103b);
        intent.putExtra("from_scene", 5);
        if (context instanceof MMActivity) {
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) context;
            mMActivity.mmSetOnActivityResultCallback(new i(eVar));
            mMActivity.startActivityForResult(intent, 1000);
            return;
        }
        if (context instanceof MMFragmentActivity) {
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) context;
            mMFragmentActivity.setMMOnFragmentActivityResult(new j(eVar));
            mMFragmentActivity.startActivityForResult(intent, 1000);
            return;
        }
        if (context instanceof Activity) {
            m2.s("MicroMsg.NativeDownloadAppManager", "downloadApp without callback, just startActivity", null);
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/webview/download/NativeDownloadAppManager", "downloadApp", "(Lcom/tencent/mm/plugin/webview/download/api/NativeDownloadAppRequest;Lcom/tencent/mm/plugin/webview/download/api/NativeDownloadAppListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/webview/download/NativeDownloadAppManager", "downloadApp", "(Lcom/tencent/mm/plugin/webview/download/api/NativeDownloadAppRequest;Lcom/tencent/mm/plugin/webview/download/api/NativeDownloadAppListener;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
