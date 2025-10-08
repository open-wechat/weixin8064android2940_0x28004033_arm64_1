package yf1;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes4.dex */
public final class c0 implements com.tencent.mm.sdk.platformtools.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f435297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f435298b;

    public c0(Bitmap bitmap, String str) {
        this.f435297a = bitmap;
        this.f435298b = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.w
    public final void a(OutputStream outputStream) throws IOException {
        try {
            m2.j("MicroMsg.Avatar.HdAvatarUpdateSmallFilePPC", "update small bitmap result:" + this.f435297a.compress(Bitmap.CompressFormat.JPEG, 100, outputStream) + " username:" + this.f435298b, null);
        } finally {
            try {
            } finally {
                try {
                    outputStream.close();
                } catch (Exception unused) {
                }
            }
        }
    }
}
