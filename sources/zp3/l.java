package zp3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a */
    public final String f446769a;

    /* renamed from: b */
    public d f446770b;

    /* renamed from: c */
    public View f446771c;

    /* renamed from: d */
    public boolean f446772d;

    public l(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        this.f446769a = key;
    }

    public final View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = this.f446771c;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.clf, (ViewGroup) null, false);
            this.f446771c = viewInflate;
        }
        kotlin.jvm.internal.o.d(viewInflate);
        w wVar = (w) this;
        wVar.f446786f = (TextView) viewInflate.findViewById(R.id.nu6);
        wVar.f446787g = (MMSwitchBtn) viewInflate.findViewById(R.id.ntt);
        wVar.c();
        return viewInflate;
    }
}
