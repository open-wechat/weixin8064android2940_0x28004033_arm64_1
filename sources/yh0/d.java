package yh0;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ h f436862d;

    public d(h hVar) {
        this.f436862d = hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    @Override // android.view.TextureView.SurfaceTextureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r7, int r8, int r9) {
        /*
            r6 = this;
            yh0.h r0 = r6.f436862d
            android.graphics.SurfaceTexture r1 = r0.f436885x
            r2 = 0
            if (r1 == 0) goto L35
            android.view.TextureView r1 = r0.f436874m
            android.graphics.SurfaceTexture r1 = r1.getSurfaceTexture()
            android.graphics.SurfaceTexture r3 = r0.f436885x
            if (r1 == r3) goto L35
            android.view.TextureView r1 = r0.f436874m     // Catch: java.lang.Exception -> L1d
            r1.setSurfaceTexture(r3)     // Catch: java.lang.Exception -> L1d
            android.graphics.SurfaceTexture r1 = r0.f436885x     // Catch: java.lang.Exception -> L1d
            r0.f436876o = r1     // Catch: java.lang.Exception -> L1d
            r0.f436885x = r2     // Catch: java.lang.Exception -> L1d
            goto L37
        L1d:
            r1 = move-exception
            java.lang.String r3 = r0.f436868d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "setSurfaceTexture error onSurfacetextureAvailable "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            r0.f436876o = r7
            goto L37
        L35:
            r0.f436876o = r7
        L37:
            r0.f436877p = r2
            r0.f436878q = r2
            r7 = 1
            r0.K = r7
            r0.l(r8, r9)
            java.lang.String r7 = r0.f436868d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "onSurfaceTextureAvailable "
            r8.<init>(r9)
            int r9 = r0.f436880s
            r8.append(r9)
            java.lang.String r9 = " "
            r8.append(r9)
            int r9 = r0.f436881t
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yh0.d.onSurfaceTextureAvailable(android.graphics.SurfaceTexture, int, int):void");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        h hVar = this.f436862d;
        if (hVar.f436886y) {
            hVar.f436885x = surfaceTexture;
        } else {
            if (surfaceTexture == hVar.f436885x) {
                hVar.f436885x = null;
            }
            hVar.f436876o = null;
        }
        m2.j(hVar.f436868d, "onSurfaceTextureDestroyed", null);
        return hVar.f436885x == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i16, int i17) {
        h hVar = this.f436862d;
        hVar.l(i16, i17);
        m2.j(hVar.f436868d, "onSurfaceTextureSizeChanged " + hVar.f436880s + " " + hVar.f436881t, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
