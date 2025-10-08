package z8;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes15.dex */
public final class e {
    public static final int[] A;
    public static final boolean[] B;
    public static final int[] C;
    public static final int[] D;
    public static final int[] E;
    public static final int[] F;

    /* renamed from: w, reason: collision with root package name */
    public static final int f442733w = c(2, 2, 2, 0);

    /* renamed from: x, reason: collision with root package name */
    public static final int f442734x;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f442735y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f442736z;

    /* renamed from: a, reason: collision with root package name */
    public final List f442737a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f442738b = new SpannableStringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public boolean f442739c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f442740d;

    /* renamed from: e, reason: collision with root package name */
    public int f442741e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f442742f;

    /* renamed from: g, reason: collision with root package name */
    public int f442743g;

    /* renamed from: h, reason: collision with root package name */
    public int f442744h;

    /* renamed from: i, reason: collision with root package name */
    public int f442745i;

    /* renamed from: j, reason: collision with root package name */
    public int f442746j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f442747k;

    /* renamed from: l, reason: collision with root package name */
    public int f442748l;

    /* renamed from: m, reason: collision with root package name */
    public int f442749m;

    /* renamed from: n, reason: collision with root package name */
    public int f442750n;

    /* renamed from: o, reason: collision with root package name */
    public int f442751o;

    /* renamed from: p, reason: collision with root package name */
    public int f442752p;

    /* renamed from: q, reason: collision with root package name */
    public int f442753q;

    /* renamed from: r, reason: collision with root package name */
    public int f442754r;

    /* renamed from: s, reason: collision with root package name */
    public int f442755s;

    /* renamed from: t, reason: collision with root package name */
    public int f442756t;

    /* renamed from: u, reason: collision with root package name */
    public int f442757u;

    /* renamed from: v, reason: collision with root package name */
    public int f442758v;

    static {
        int iC = c(0, 0, 0, 0);
        f442734x = iC;
        int iC2 = c(0, 0, 0, 3);
        f442735y = new int[]{0, 0, 0, 0, 0, 2, 0};
        f442736z = new int[]{0, 0, 0, 0, 0, 0, 2};
        A = new int[]{3, 3, 3, 3, 3, 3, 1};
        B = new boolean[]{false, false, false, true, true, true, false};
        C = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
        D = new int[]{0, 1, 2, 3, 4, 3, 4};
        E = new int[]{0, 0, 0, 0, 0, 3, 3};
        F = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
    }

    public e() {
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(int r4, int r5, int r6, int r7) {
        /*
            r0 = 0
            r1 = 4
            j9.a.c(r4, r0, r1)
            j9.a.c(r5, r0, r1)
            j9.a.c(r6, r0, r1)
            j9.a.c(r7, r0, r1)
            r1 = 1
            r2 = 255(0xff, float:3.57E-43)
            if (r7 == 0) goto L21
            if (r7 == r1) goto L21
            r3 = 2
            if (r7 == r3) goto L1e
            r3 = 3
            if (r7 == r3) goto L1c
            goto L21
        L1c:
            r7 = r0
            goto L22
        L1e:
            r7 = 127(0x7f, float:1.78E-43)
            goto L22
        L21:
            r7 = r2
        L22:
            if (r4 <= r1) goto L26
            r4 = r2
            goto L27
        L26:
            r4 = r0
        L27:
            if (r5 <= r1) goto L2b
            r5 = r2
            goto L2c
        L2b:
            r5 = r0
        L2c:
            if (r6 <= r1) goto L2f
            r0 = r2
        L2f:
            int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: z8.e.c(int, int, int, int):int");
    }

    public void a(char c16) {
        SpannableStringBuilder spannableStringBuilder = this.f442738b;
        if (c16 != '\n') {
            spannableStringBuilder.append(c16);
            return;
        }
        List list = this.f442737a;
        ((LinkedList) list).add(b());
        spannableStringBuilder.clear();
        if (this.f442752p != -1) {
            this.f442752p = 0;
        }
        if (this.f442753q != -1) {
            this.f442753q = 0;
        }
        if (this.f442754r != -1) {
            this.f442754r = 0;
        }
        if (this.f442756t != -1) {
            this.f442756t = 0;
        }
        while (true) {
            if ((!this.f442747k || ((LinkedList) list).size() < this.f442746j) && ((LinkedList) list).size() < 15) {
                return;
            } else {
                ((LinkedList) list).remove(0);
            }
        }
    }

    public SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f442738b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f442752p != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f442752p, length, 33);
            }
            if (this.f442753q != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f442753q, length, 33);
            }
            if (this.f442754r != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f442755s), this.f442754r, length, 33);
            }
            if (this.f442756t != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f442757u), this.f442756t, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public void d() {
        ((LinkedList) this.f442737a).clear();
        this.f442738b.clear();
        this.f442752p = -1;
        this.f442753q = -1;
        this.f442754r = -1;
        this.f442756t = -1;
        this.f442758v = 0;
        this.f442739c = false;
        this.f442740d = false;
        this.f442741e = 4;
        this.f442742f = false;
        this.f442743g = 0;
        this.f442744h = 0;
        this.f442745i = 0;
        this.f442746j = 15;
        this.f442747k = true;
        this.f442748l = 0;
        this.f442749m = 0;
        this.f442750n = 0;
        int i16 = f442734x;
        this.f442751o = i16;
        this.f442755s = f442733w;
        this.f442757u = i16;
    }

    public void e(int i16, int i17, int i18, boolean z16, boolean z17, int i19, int i26) {
        int i27 = this.f442752p;
        SpannableStringBuilder spannableStringBuilder = this.f442738b;
        if (i27 != -1) {
            if (!z16) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f442752p, spannableStringBuilder.length(), 33);
                this.f442752p = -1;
            }
        } else if (z16) {
            this.f442752p = spannableStringBuilder.length();
        }
        if (this.f442753q == -1) {
            if (z17) {
                this.f442753q = spannableStringBuilder.length();
            }
        } else {
            if (z17) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f442753q, spannableStringBuilder.length(), 33);
            this.f442753q = -1;
        }
    }

    public void f(int i16, int i17, int i18) {
        int i19 = this.f442754r;
        SpannableStringBuilder spannableStringBuilder = this.f442738b;
        if (i19 != -1 && this.f442755s != i16) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f442755s), this.f442754r, spannableStringBuilder.length(), 33);
        }
        if (i16 != f442733w) {
            this.f442754r = spannableStringBuilder.length();
            this.f442755s = i16;
        }
        if (this.f442756t != -1 && this.f442757u != i17) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f442757u), this.f442756t, spannableStringBuilder.length(), 33);
        }
        if (i17 != f442734x) {
            this.f442756t = spannableStringBuilder.length();
            this.f442757u = i17;
        }
    }
}
