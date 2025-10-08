package yi;

import android.view.View;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public interface j {
    static /* synthetic */ void a(j jVar, String str, View view, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i16 & 4) != 0) {
            str2 = null;
        }
        ((cy0.m) jVar).i(str, view, str2);
    }

    static /* synthetic */ Object b(j jVar, String str, String str2, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        return ((cy0.m) jVar).h(str, str2, continuation);
    }

    static void c(j jVar, String url, View pagView, String customText, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i16 & 8) != 0) {
            str = null;
        }
        cy0.m mVar = (cy0.m) jVar;
        mVar.getClass();
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(pagView, "pagView");
        kotlin.jvm.internal.o.g(customText, "customText");
        pagView.setTag(R.id.ko4, customText);
        mVar.i(url, pagView, str);
    }

    static /* synthetic */ Object d(j jVar, String str, String str2, Continuation continuation, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadRfx");
        }
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        return ((cy0.m) jVar).j(str, str2, continuation);
    }
}
