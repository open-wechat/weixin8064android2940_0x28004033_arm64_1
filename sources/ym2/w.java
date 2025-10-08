package ym2;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager;
import xm2.o9;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o9 f437844d;

    /* renamed from: e */
    public final /* synthetic */ FinderThumbPlayerProxy f437845e;

    /* renamed from: f */
    public final /* synthetic */ FinderVideoAutoPlayManager f437846f;

    /* renamed from: g */
    public final /* synthetic */ h3 f437847g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(o9 o9Var, FinderThumbPlayerProxy finderThumbPlayerProxy, FinderVideoAutoPlayManager finderVideoAutoPlayManager, h3 h3Var) {
        super(1);
        this.f437844d = o9Var;
        this.f437845e = finderThumbPlayerProxy;
        this.f437846f = finderVideoAutoPlayManager;
        this.f437847g = h3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00bc  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r9) {
        /*
            r8 = this;
            xm2.o9 r9 = (xm2.o9) r9
            java.lang.String r0 = "view"
            kotlin.jvm.internal.o.g(r9, r0)
            android.view.View r0 = r9.getVideoView()
            r1 = 1
            r2 = 0
            xm2.o9 r3 = r8.f437844d
            if (r3 == 0) goto L19
            boolean r3 = kotlin.jvm.internal.o.b(r0, r3)
            if (r3 == 0) goto L19
            r3 = r1
            goto L1a
        L19:
            r3 = r2
        L1a:
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r4 = r8.f437845e
            if (r4 == 0) goto L26
            boolean r0 = kotlin.jvm.internal.o.b(r0, r4)
            if (r0 == 0) goto L26
            r0 = r1
            goto L27
        L26:
            r0 = r2
        L27:
            if (r3 != 0) goto Lbc
            if (r0 != 0) goto Lbc
            com.tencent.mm.plugin.finder.video.autoplay.FinderVideoAutoPlayManager r0 = r8.f437846f
            r0.getClass()
            java.lang.Class<ap.i> r0 = ap.i.class
            bv4.m r0 = bv4.n0.c(r0)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r0, r3)
            ap.i r0 = (ap.i) r0
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r0 = r0.s0()
            java.lang.Object r0 = r0.p()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L51
            goto Lb8
        L51:
            androidx.recyclerview.widget.h3 r0 = r8.f437847g
            boolean r3 = r0 instanceof c75.s0
            if (r3 != 0) goto L59
            goto Lb8
        L59:
            c75.s0 r0 = (c75.s0) r0
            java.lang.Object r3 = r0.f20435i
            boolean r4 = r3 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            r5 = 0
            if (r4 == 0) goto L65
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r3 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r3
            goto L66
        L65:
            r3 = r5
        L66:
            if (r3 != 0) goto L69
            goto Lb8
        L69:
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r3.getFeedObject()
            int r3 = r3.getMediaType()
            r4 = 2
            if (r3 == r4) goto L75
            goto Lb8
        L75:
            r3 = 2131307055(0x7f092a2f, float:1.8232327E38)
            android.view.View r0 = r0.n(r3)
            com.tencent.mm.plugin.finder.view.image.FinderImageBanner r0 = (com.tencent.mm.plugin.finder.view.image.FinderImageBanner) r0
            r0.getClass()
            on2.h r3 = r0.imageAdapter
            int r3 = r3.getItemCount()
            r4 = r2
        L88:
            if (r4 >= r3) goto Lb8
            android.view.View r6 = r0.getMediaView()
            com.tencent.mm.view.RecyclerHorizontalViewPager r6 = (com.tencent.mm.view.RecyclerHorizontalViewPager) r6
            androidx.recyclerview.widget.h3 r6 = r6.o0(r4)
            if (r6 == 0) goto La4
            android.view.View r6 = r6.itemView
            if (r6 == 0) goto La4
            r7 = 2131304497(0x7f092031, float:1.8227138E38)
            android.view.View r6 = r6.findViewById(r7)
            com.tencent.mm.plugin.finder.view.image.FinderLivePhotoLayout r6 = (com.tencent.mm.plugin.finder.view.image.FinderLivePhotoLayout) r6
            goto La5
        La4:
            r6 = r5
        La5:
            if (r6 == 0) goto Lac
            xm2.o9 r6 = r6.getVideoView()
            goto Lad
        Lac:
            r6 = r5
        Lad:
            boolean r6 = kotlin.jvm.internal.o.b(r6, r9)
            if (r6 == 0) goto Lb5
            r9 = r1
            goto Lb9
        Lb5:
            int r4 = r4 + 1
            goto L88
        Lb8:
            r9 = r2
        Lb9:
            if (r9 != 0) goto Lbc
            goto Lbd
        Lbc:
            r1 = r2
        Lbd:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.w.invoke(java.lang.Object):java.lang.Object");
    }
}
