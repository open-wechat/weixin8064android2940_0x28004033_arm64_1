package yw4;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes13.dex */
public final class j implements e {

    /* renamed from: a, reason: collision with root package name */
    public RenderScript f440161a;

    /* renamed from: b, reason: collision with root package name */
    public final ScriptIntrinsicBlur f440162b;

    /* renamed from: c, reason: collision with root package name */
    public Allocation f440163c;

    /* renamed from: d, reason: collision with root package name */
    public int f440164d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f440165e = -1;

    public j(Context context) {
        m2.j("MicroMsg.RenderScriptBlur", "rs create: %s", this);
        String str = z.f182616a;
        RenderScript renderScriptCreate = RenderScript.create(context);
        this.f440161a = renderScriptCreate;
        this.f440162b = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    @Override // yw4.e
    public Bitmap.Config a() {
        return Bitmap.Config.ARGB_8888;
    }

    @Override // yw4.e
    public final Bitmap b(Bitmap bitmap, float f16) {
        RenderScript renderScript = this.f440161a;
        if (renderScript == null) {
            throw new NullPointerException("RenderScript has been destroyed!!! " + toString());
        }
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap);
        if (!(bitmap.getHeight() == this.f440165e && bitmap.getWidth() == this.f440164d)) {
            Allocation allocation = this.f440163c;
            if (allocation != null) {
                allocation.destroy();
            }
            this.f440163c = Allocation.createTyped(this.f440161a, allocationCreateFromBitmap.getType());
            this.f440164d = bitmap.getWidth();
            this.f440165e = bitmap.getHeight();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.f440162b;
        scriptIntrinsicBlur.setRadius(f16);
        scriptIntrinsicBlur.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlur.forEach(this.f440163c);
        this.f440163c.copyTo(bitmap);
        allocationCreateFromBitmap.destroy();
        return bitmap;
    }

    @Override // yw4.e
    public final void destroy() {
        m2.j("MicroMsg.RenderScriptBlur", "destroy %s", toString());
        this.f440162b.destroy();
        RenderScript renderScript = this.f440161a;
        if (renderScript != null) {
            renderScript.destroy();
            this.f440161a = null;
        } else {
            m2.e("MicroMsg.RenderScriptBlur", "RenderScript has already been destroyed!!! %s", this);
        }
        Allocation allocation = this.f440163c;
        if (allocation != null) {
            allocation.destroy();
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.f440161a != null) {
            m2.e("MicroMsg.RenderScriptBlur", "RS leak warning: maybe you forget to call destroy!!! %s", this);
        }
    }
}
