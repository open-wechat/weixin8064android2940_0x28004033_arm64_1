package yl0;

import androidx.camera.core.SurfaceRequest;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437583d;

    /* renamed from: e */
    public final /* synthetic */ SurfaceRequest f437584e;

    /* renamed from: f */
    public final /* synthetic */ z f437585f;

    /* renamed from: g */
    public final /* synthetic */ ql0.x f437586g;

    /* renamed from: h */
    public final /* synthetic */ ql0.y f437587h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(SurfaceRequest surfaceRequest, z zVar, ql0.x xVar, ql0.y yVar, Continuation continuation) {
        super(2, continuation);
        this.f437584e = surfaceRequest;
        this.f437585f = zVar;
        this.f437586g = xVar;
        this.f437587h = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f437584e, this.f437585f, this.f437586g, this.f437587h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f437583d
            ql0.x r2 = r11.f437586g
            java.lang.String r3 = "MicroMsg.Camera.CameraXImpl"
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            yl0.z r8 = r11.f437585f
            androidx.camera.core.SurfaceRequest r9 = r11.f437584e
            if (r1 == 0) goto L2d
            if (r1 == r6) goto L29
            if (r1 == r5) goto L25
            if (r1 != r4) goto L1d
            kotlin.ResultKt.throwOnFailure(r12)
            goto La4
        L1d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L25:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L8c
        L29:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L80
        L2d:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "onSurfaceRequested:"
            r12.<init>(r1)
            android.util.Size r1 = r9.getResolution()
            r12.append(r1)
            java.lang.String r1 = " rotate:"
            r12.append(r1)
            androidx.camera.core.Preview r1 = r8.f437632z
            if (r1 == 0) goto L51
            int r1 = r1.getTargetRotation()
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r1)
            goto L52
        L51:
            r10 = r7
        L52:
            r12.append(r10)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r12, r7)
            android.util.Size r12 = r9.getResolution()
            int r12 = r12.getWidth()
            android.util.Size r1 = r9.getResolution()
            int r1 = r1.getHeight()
            r11.f437583d = r6
            r2.getClass()
            ql0.v r6 = new ql0.v
            r6.<init>(r2, r12, r1, r7)
            java.lang.String r12 = "updateInputSize"
            java.lang.Object r12 = r2.m(r12, r6, r11)
            if (r12 != r0) goto L80
            return r0
        L80:
            r11.f437583d = r5
            r8.getClass()
            java.lang.Object r12 = vl0.f.G(r8, r11)
            if (r12 != r0) goto L8c
            return r0
        L8c:
            android.util.Size r12 = yl0.z.F
            r8.getClass()
            r11.f437583d = r4
            r2.getClass()
            ql0.j r12 = new ql0.j
            r12.<init>(r2, r7)
            java.lang.String r1 = "getGlInputSurface"
            java.lang.Object r12 = r2.m(r1, r12, r11)
            if (r12 != r0) goto La4
            return r0
        La4:
            android.view.Surface r12 = (android.view.Surface) r12
            oh5.f0 r0 = oh5.f0.f319900a
            if (r12 != 0) goto Lb0
            java.lang.String r12 = "getGLInputSurface error"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r12, r7)
            return r0
        Lb0:
            yl0.o r1 = new yl0.o
            ql0.y r2 = r11.f437587h
            r1.<init>(r2, r8)
            r9.provideSurface(r12, r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yl0.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
