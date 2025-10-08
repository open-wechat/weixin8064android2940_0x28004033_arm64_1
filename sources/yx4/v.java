package yx4;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import dl.ct;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes3.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f440323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultEvent f440324e;

    public v(w wVar, ScanTranslationResultEvent scanTranslationResultEvent) {
        this.f440323d = wVar;
        this.f440324e = scanTranslationResultEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f440323d;
        int i16 = wVar.f440325a;
        ScanTranslationResultEvent scanTranslationResultEvent = this.f440324e;
        ct ctVar = scanTranslationResultEvent.f52085g;
        if (i16 == ctVar.f212513a) {
            if (ctVar.f212515c && wVar.f440326b != null && wVar.f440327c != null) {
                if (w6.k(ctVar.f212516d)) {
                    Intent intent = new Intent();
                    Activity activity = wVar.f440326b;
                    kotlin.jvm.internal.o.d(activity);
                    Intent className = intent.setClassName(activity, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                    kotlin.jvm.internal.o.f(className, "setClassName(...)");
                    className.putExtra("original_file_path", wVar.f440328d);
                    i8 i8Var = wVar.f440327c;
                    kotlin.jvm.internal.o.d(i8Var);
                    className.putExtra("msg_id", i8Var.getMsgId());
                    i8 i8Var2 = wVar.f440327c;
                    kotlin.jvm.internal.o.d(i8Var2);
                    className.putExtra("msg_talker", i8Var2.V0());
                    className.putExtra("translate_source", scanTranslationResultEvent.f52085g.f212514b);
                    e0 e0Var = wVar.f440329e;
                    if (e0Var != null) {
                        kotlin.jvm.internal.o.d(e0Var);
                        className.putExtra("fileid", e0Var.f());
                        e0 e0Var2 = wVar.f440329e;
                        kotlin.jvm.internal.o.d(e0Var2);
                        className.putExtra("aeskey", e0Var2.d());
                    }
                    Activity activity2 = wVar.f440326b;
                    kotlin.jvm.internal.o.d(activity2);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(className);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity2, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/query/ScanTransImage$scanTranslationResultEventListener$1$callback$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity2, "com/tencent/mm/ui/chatting/gallery/query/ScanTransImage$scanTranslationResultEventListener$1$callback$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    Activity activity3 = wVar.f440326b;
                    kotlin.jvm.internal.o.d(activity3);
                    activity3.finish();
                    Activity activity4 = wVar.f440326b;
                    kotlin.jvm.internal.o.d(activity4);
                    activity4.overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
                    return;
                }
                m2.s("MicroMsg.ScanTransImageUtil", "trans result path %s not exist!", scanTranslationResultEvent.f52085g.f212516d);
            }
            Activity activity5 = wVar.f440326b;
            e1.F(activity5, activity5 != null ? activity5.getString(R.string.iaw) : null, "", false, null);
        }
    }
}
