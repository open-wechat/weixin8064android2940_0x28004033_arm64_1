package zl2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public final class y extends UIComponent implements dm.j {

    /* renamed from: d */
    public String f446151d;

    /* renamed from: e */
    public String f446152e;

    /* renamed from: f */
    public String f446153f;

    /* renamed from: g */
    public di5.l f446154g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x004a  */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r3, int r4, dm.f r5, dm.g r6, boolean r7) {
        /*
            r2 = this;
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "mediaId:"
            r5.<init>(r7)
            r5.append(r3)
            java.lang.String r7 = " startRet:"
            r5.append(r7)
            r5.append(r4)
            java.lang.String r7 = " sceneResult:"
            r5.append(r7)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r7 = 0
            java.lang.String r0 = "FinderPostAudioUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r7)
            r5 = 0
            if (r6 == 0) goto L2b
            int r7 = r6.field_retCode
            goto L2c
        L2b:
            r7 = r5
        L2c:
            java.lang.String r0 = ""
            if (r4 == 0) goto L34
            r1 = -21005(0xffffffffffffadf3, float:NaN)
            if (r4 != r1) goto L36
        L34:
            if (r7 == 0) goto L3e
        L36:
            di5.l r3 = r2.f446154g
            if (r3 == 0) goto L3d
            r3.invoke(r0)
        L3d:
            return r5
        L3e:
            java.lang.String r4 = r2.f446153f
            if (r4 == 0) goto L4a
            boolean r3 = r4.equals(r3)
            r4 = 1
            if (r3 != r4) goto L4a
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 == 0) goto L5c
            if (r6 == 0) goto L5c
            java.lang.String r3 = r6.field_fileUrl
            if (r3 != 0) goto L54
            goto L55
        L54:
            r0 = r3
        L55:
            di5.l r3 = r2.f446154g
            if (r3 == 0) goto L5c
            r3.invoke(r0)
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: zl2.y.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
