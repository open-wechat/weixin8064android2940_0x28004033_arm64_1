package yd1;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ long f434862d;

    /* renamed from: e */
    public final /* synthetic */ d f434863e;

    /* renamed from: f */
    public final /* synthetic */ View f434864f;

    /* renamed from: g */
    public final /* synthetic */ Bitmap f434865g;

    /* renamed from: h */
    public final /* synthetic */ Bitmap f434866h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j16, d dVar, View view, Bitmap bitmap, Bitmap bitmap2) {
        super(1);
        this.f434862d = j16;
        this.f434863e = dVar;
        this.f434864f = view;
        this.f434865g = bitmap;
        this.f434866h = bitmap2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            m2.j("MicroMsg.HalfScreenBackgroundEmbedRenderer", "requestEffect cost[" + (System.currentTimeMillis() - this.f434862d) + ']', null);
            d dVar = this.f434863e;
            dVar.f434868f = bitmap;
            dVar.f434869g = false;
            View view = this.f434864f;
            Object parent = view != null ? view.getParent() : null;
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.invalidate();
            }
        }
        this.f434865g.recycle();
        this.f434866h.recycle();
        return f0.f319900a;
    }
}
