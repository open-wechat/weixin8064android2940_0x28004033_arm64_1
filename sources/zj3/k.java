package zj3;

import android.view.View;
import c75.s0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f445302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f445303e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f445304f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, View view, s0 s0Var) {
        super(1);
        this.f445302d = mVar;
        this.f445303e = view;
        this.f445304f = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        m mVar = this.f445302d;
        if (iIntValue == 0) {
            mVar.a(this.f445303e);
        } else {
            mVar.c(this.f445304f);
        }
        return f0.f319900a;
    }
}
