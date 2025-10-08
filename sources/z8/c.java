package z8;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import j9.p;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import x61.b0;
import x61.r;
import x61.z0;

/* loaded from: classes15.dex */
public final class c extends h {

    /* renamed from: r */
    public static final int[] f442713r = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: s */
    public static final int[] f442714s = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: t */
    public static final int[] f442715t = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: u */
    public static final int[] f442716u = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, z0.CTRL_INDEX, 247, 209, 241, 9632};

    /* renamed from: v */
    public static final int[] f442717v = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, b0.CTRL_INDEX, com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX, 234, 238, 244, 251};

    /* renamed from: w */
    public static final int[] f442718w = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, r.CTRL_INDEX, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, mc.CTRL_INDEX, 219, 171, 187};

    /* renamed from: x */
    public static final int[] f442719x = {195, 227, 205, 204, i6.CTRL_INDEX, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, la.CTRL_INDEX, com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: g */
    public final int f442721g;

    /* renamed from: h */
    public final int f442722h;

    /* renamed from: k */
    public List f442725k;

    /* renamed from: l */
    public List f442726l;

    /* renamed from: m */
    public int f442727m;

    /* renamed from: n */
    public int f442728n;

    /* renamed from: o */
    public boolean f442729o;

    /* renamed from: p */
    public byte f442730p;

    /* renamed from: q */
    public byte f442731q;

    /* renamed from: f */
    public final p f442720f = new p();

    /* renamed from: i */
    public final LinkedList f442723i = new LinkedList();

    /* renamed from: j */
    public b f442724j = new b(0, 4);

    public c(String str, int i16) {
        this.f442721g = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i16 == 3 || i16 == 4) {
            this.f442722h = 2;
        } else {
            this.f442722h = 1;
        }
        i(0);
        h();
    }

    @Override // z8.h
    public y8.d d() {
        List list = this.f442725k;
        this.f442726l = list;
        return new j(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0138  */
    @Override // z8.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(y8.i r17) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z8.c.e(y8.i):void");
    }

    @Override // z8.h
    public boolean f() {
        return this.f442725k != this.f442726l;
    }

    @Override // z8.h, e8.e
    public void flush() {
        super.flush();
        this.f442725k = null;
        this.f442726l = null;
        i(0);
        h();
        this.f442728n = 4;
        this.f442729o = false;
        this.f442730p = (byte) 0;
        this.f442731q = (byte) 0;
    }

    public final List g() {
        int i16;
        float f16;
        int i17;
        int i18;
        y8.a aVar;
        ArrayList arrayList = new ArrayList();
        int i19 = 0;
        while (true) {
            LinkedList linkedList = this.f442723i;
            if (i19 >= linkedList.size()) {
                return arrayList;
            }
            b bVar = (b) linkedList.get(i19);
            bVar.getClass();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i26 = 0;
            while (true) {
                LinkedList linkedList2 = (LinkedList) bVar.f442705c;
                if (i26 >= linkedList2.size()) {
                    break;
                }
                spannableStringBuilder.append((CharSequence) linkedList2.get(i26));
                spannableStringBuilder.append('\n');
                i26++;
            }
            spannableStringBuilder.append((CharSequence) bVar.a());
            if (spannableStringBuilder.length() == 0) {
                aVar = null;
            } else {
                int i27 = bVar.f442708f + bVar.f442709g;
                int length = i27 - ((32 - i27) - spannableStringBuilder.length());
                if (bVar.f442710h == 2 && Math.abs(length) < 3) {
                    f16 = 0.5f;
                    i16 = 1;
                } else if (bVar.f442710h != 2 || length <= 0) {
                    i16 = 0;
                    f16 = ((i27 / 32.0f) * 0.8f) + 0.1f;
                } else {
                    f16 = (((32 - r6) / 32.0f) * 0.8f) + 0.1f;
                    i16 = 2;
                }
                if (bVar.f442710h == 1 || (i17 = bVar.f442707e) > 7) {
                    i17 = (bVar.f442707e - 15) - 2;
                    i18 = 2;
                } else {
                    i18 = 0;
                }
                aVar = new y8.a(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i17, 1, i18, f16, i16, Float.MIN_VALUE);
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
            i19++;
        }
    }

    public final void h() {
        this.f442724j.c(this.f442727m, this.f442728n);
        LinkedList linkedList = this.f442723i;
        linkedList.clear();
        linkedList.add(this.f442724j);
    }

    public final void i(int i16) {
        int i17 = this.f442727m;
        if (i17 == i16) {
            return;
        }
        this.f442727m = i16;
        h();
        if (i17 == 3 || i16 == 1 || i16 == 0) {
            this.f442725k = null;
        }
    }

    @Override // z8.h, e8.e
    public void release() {
    }
}
