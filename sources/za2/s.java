package za2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import wa2.m0;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a */
    public final m0 f443107a;

    /* renamed from: b */
    public final int f443108b;

    /* renamed from: c */
    public final TextView f443109c;

    /* renamed from: d */
    public final View f443110d;

    /* renamed from: e */
    public final WeImageView f443111e;

    /* renamed from: f */
    public final TextView f443112f;

    /* renamed from: g */
    public final oh5.g f443113g;

    /* renamed from: h */
    public q2 f443114h;

    /* renamed from: i */
    public l92.a f443115i;

    public s(View micTagLayout, m0 pluginAbility) {
        kotlin.jvm.internal.o.g(micTagLayout, "micTagLayout");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        this.f443107a = pluginAbility;
        this.f443108b = 60;
        TextView textView = (TextView) micTagLayout.findViewById(R.id.qx9);
        this.f443109c = textView;
        this.f443110d = micTagLayout.findViewById(R.id.rvx);
        this.f443111e = (WeImageView) micTagLayout.findViewById(R.id.in7);
        TextView textView2 = (TextView) micTagLayout.findViewById(R.id.rvy);
        this.f443112f = textView2;
        this.f443113g = oh5.h.a(r.f443106d);
        if (textView != null) {
            sj.a(textView);
        }
        if (textView2 != null) {
            sj.a(textView2);
        }
    }

    public final String a() {
        xd2.p pVar;
        StringBuilder sb6 = new StringBuilder("MicTagLocationWidget_");
        l92.a aVar = this.f443115i;
        sb6.append((aVar == null || (pVar = aVar.f296806a) == null) ? null : pVar.f422722d);
        return sb6.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0095, code lost:
    
        if ((r5 != null && r5.a()) == false) goto L140;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r19, l92.a r20) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: za2.s.b(int, l92.a):void");
    }

    public final void c() {
        String strA = a();
        StringBuilder sb6 = new StringBuilder("onDetach isActive: ");
        q2 q2Var = this.f443114h;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        m2.j(strA, sb6.toString(), null);
        q2 q2Var2 = this.f443114h;
        if (q2Var2 != null) {
            o2.a(q2Var2, null, 1, null);
        }
    }
}
