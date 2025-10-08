package zp;

import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b extends f {

    /* renamed from: p, reason: collision with root package name */
    public final String f446525p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(EmojiInfo emojiInfo) {
        super(emojiInfo);
        o.g(emojiInfo, "emojiInfo");
        this.f446525p = emojiInfo.getMd5() + "_cover";
    }

    @Override // zp.f
    public String e() {
        return this.f446525p;
    }

    @Override // zp.f
    public void f(boolean z16) {
        super.f(z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            r14 = this;
            r0 = 1
            r14.f446532h = r0
            xp.h r1 = new xp.h
            r1.<init>()
            com.tencent.mm.api.IEmojiInfo r2 = r14.f446530f
            java.lang.String r3 = "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo"
            kotlin.jvm.internal.o.e(r2, r3)
            com.tencent.mm.storage.emotion.EmojiInfo r2 = (com.tencent.mm.storage.emotion.EmojiInfo) r2
            zp.a r3 = new zp.a
            r3.<init>(r14)
            vp.c r4 = vp.c.f385283a
            java.lang.String r5 = r2.getMd5()
            android.graphics.Bitmap r5 = r4.a(r5)
            if (r5 == 0) goto L24
            goto Lab
        L24:
            java.lang.String r6 = r2.field_groupId
            java.lang.String r7 = "17"
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            r7 = 0
            if (r6 != 0) goto L6d
            java.lang.String r6 = r2.getMd5()
            boolean r6 = ru1.m.m(r6)
            if (r6 == 0) goto L3a
            goto L6d
        L3a:
            java.lang.String r6 = r2.i0()
            boolean r6 = com.tencent.mm.vfs.w6.k(r6)
            if (r6 == 0) goto La0
            android.graphics.BitmapFactory$Options r5 = new android.graphics.BitmapFactory$Options
            r5.<init>()
            r6 = 120(0x78, float:1.68E-43)
            r5.outWidth = r6
            r5.outHeight = r6
            java.lang.String r8 = r2.i0()
            android.graphics.Bitmap r5 = com.tencent.mm.sdk.platformtools.x.F(r8, r5)
            if (r5 != 0) goto L5a
            goto Laa
        L5a:
            int r8 = r5.getWidth()
            if (r8 > r6) goto L66
            int r8 = r5.getHeight()
            if (r8 <= r6) goto La0
        L66:
            android.graphics.Bitmap r5 = com.tencent.mm.sdk.platformtools.x.N(r5, r6, r6, r7, r0)
            if (r5 != 0) goto La0
            goto Laa
        L6d:
            java.lang.String r8 = r2.getName()
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r6 != 0) goto La0
            kotlin.jvm.internal.o.d(r8)
            java.lang.String r5 = "."
            java.lang.String[] r9 = new java.lang.String[]{r5}
            r10 = 0
            r11 = 0
            r12 = 6
            r13 = 0
            java.util.List r5 = wk5.n0.b0(r8, r9, r10, r11, r12, r13)
            java.lang.Object r5 = r5.get(r7)
            java.lang.String r5 = (java.lang.String) r5
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.a3.f181961b
            java.lang.String r9 = "drawable"
            int r5 = r6.getIdentifier(r5, r9, r8)
            android.graphics.Bitmap r5 = com.tencent.mm.graphics.e.e(r6, r5)
        La0:
            if (r5 == 0) goto Laa
            java.lang.String r6 = r2.getMd5()
            r4.b(r6, r5)
            goto Lab
        Laa:
            r0 = r7
        Lab:
            if (r0 == 0) goto Lb3
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.invoke(r0)
            goto Lcf
        Lb3:
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r0 == 0) goto Lcc
            vj.b7 r0 = r2.o1()
            vj.b7 r4 = vj.b7.STATUS_SUCCESS
            if (r0 != r4) goto Lcc
            xp.l r0 = new xp.l
            xp.f r4 = new xp.f
            r4.<init>(r3, r1, r2)
            r0.<init>(r2, r4)
            goto Lcf
        Lcc:
            r1.a(r2, r3)
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zp.b.run():void");
    }
}
