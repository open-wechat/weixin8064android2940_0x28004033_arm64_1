package za;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class d implements Closeable, Flushable {

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f443016o = new String[128];

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f443017p;

    /* renamed from: d, reason: collision with root package name */
    public final Writer f443018d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f443019e;

    /* renamed from: f, reason: collision with root package name */
    public int f443020f;

    /* renamed from: g, reason: collision with root package name */
    public String f443021g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f443022h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f443023i;

    /* renamed from: m, reason: collision with root package name */
    public String f443024m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f443025n;

    static {
        for (int i16 = 0; i16 <= 31; i16++) {
            f443016o[i16] = String.format("\\u%04x", Integer.valueOf(i16));
        }
        String[] strArr = f443016o;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f443017p = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public d(Writer writer) {
        int[] iArr = new int[32];
        this.f443019e = iArr;
        this.f443020f = 0;
        if (iArr.length == 0) {
            this.f443019e = Arrays.copyOf(iArr, 0 * 2);
        }
        int[] iArr2 = this.f443019e;
        int i16 = this.f443020f;
        this.f443020f = i16 + 1;
        iArr2[i16] = 6;
        this.f443021g = ":";
        this.f443025n = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f443018d = writer;
    }

    public d A(String str) throws IOException {
        if (str == null) {
            return q();
        }
        C();
        a();
        u(str);
        return this;
    }

    public d B(boolean z16) throws IOException {
        C();
        a();
        this.f443018d.write(z16 ? "true" : "false");
        return this;
    }

    public final void C() throws IOException {
        if (this.f443024m != null) {
            int iT = t();
            if (iT == 5) {
                this.f443018d.write(44);
            } else if (iT != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            n();
            this.f443019e[this.f443020f - 1] = 4;
            u(this.f443024m);
            this.f443024m = null;
        }
    }

    public final void a() throws IOException {
        int iT = t();
        if (iT == 1) {
            this.f443019e[this.f443020f - 1] = 2;
            n();
            return;
        }
        Writer writer = this.f443018d;
        if (iT == 2) {
            writer.append(',');
            n();
        } else {
            if (iT == 4) {
                writer.append((CharSequence) this.f443021g);
                this.f443019e[this.f443020f - 1] = 5;
                return;
            }
            if (iT != 6) {
                if (iT != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f443022h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f443019e[this.f443020f - 1] = 7;
        }
    }

    public d b() throws IOException {
        C();
        a();
        int i16 = this.f443020f;
        int[] iArr = this.f443019e;
        if (i16 == iArr.length) {
            this.f443019e = Arrays.copyOf(iArr, i16 * 2);
        }
        int[] iArr2 = this.f443019e;
        int i17 = this.f443020f;
        this.f443020f = i17 + 1;
        iArr2[i17] = 1;
        this.f443018d.write(91);
        return this;
    }

    public d c() throws IOException {
        C();
        a();
        int i16 = this.f443020f;
        int[] iArr = this.f443019e;
        if (i16 == iArr.length) {
            this.f443019e = Arrays.copyOf(iArr, i16 * 2);
        }
        int[] iArr2 = this.f443019e;
        int i17 = this.f443020f;
        this.f443020f = i17 + 1;
        iArr2[i17] = 3;
        this.f443018d.write(123);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f443018d.close();
        int i16 = this.f443020f;
        if (i16 > 1 || (i16 == 1 && this.f443019e[i16 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f443020f = 0;
    }

    public final d f(int i16, int i17, char c16) throws IOException {
        int iT = t();
        if (iT != i17 && iT != i16) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f443024m != null) {
            throw new IllegalStateException("Dangling name: " + this.f443024m);
        }
        this.f443020f--;
        if (iT == i17) {
            n();
        }
        this.f443018d.write(c16);
        return this;
    }

    public void flush() throws IOException {
        if (this.f443020f == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f443018d.flush();
    }

    public d i() throws IOException {
        f(1, 2, ']');
        return this;
    }

    public d j() throws IOException {
        f(3, 5, '}');
        return this;
    }

    public d k(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f443024m != null) {
            throw new IllegalStateException();
        }
        if (this.f443020f == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f443024m = str;
        return this;
    }

    public final void n() {
    }

    public d q() throws IOException {
        if (this.f443024m != null) {
            if (!this.f443025n) {
                this.f443024m = null;
                return this;
            }
            C();
        }
        a();
        this.f443018d.write("null");
        return this;
    }

    public final int t() {
        int i16 = this.f443020f;
        if (i16 != 0) {
            return this.f443019e[i16 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f443023i
            if (r0 == 0) goto L7
            java.lang.String[] r0 = za.d.f443017p
            goto L9
        L7:
            java.lang.String[] r0 = za.d.f443016o
        L9:
            java.io.Writer r1 = r8.f443018d
            r2 = 34
            r1.write(r2)
            int r3 = r9.length()
            r4 = 0
            r5 = r4
        L16:
            if (r4 >= r3) goto L41
            char r6 = r9.charAt(r4)
            r7 = 128(0x80, float:1.8E-43)
            if (r6 >= r7) goto L25
            r6 = r0[r6]
            if (r6 != 0) goto L32
            goto L3e
        L25:
            r7 = 8232(0x2028, float:1.1535E-41)
            if (r6 != r7) goto L2c
            java.lang.String r6 = "\\u2028"
            goto L32
        L2c:
            r7 = 8233(0x2029, float:1.1537E-41)
            if (r6 != r7) goto L3e
            java.lang.String r6 = "\\u2029"
        L32:
            if (r5 >= r4) goto L39
            int r7 = r4 - r5
            r1.write(r9, r5, r7)
        L39:
            r1.write(r6)
            int r5 = r4 + 1
        L3e:
            int r4 = r4 + 1
            goto L16
        L41:
            if (r5 >= r3) goto L47
            int r3 = r3 - r5
            r1.write(r9, r5, r3)
        L47:
            r1.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: za.d.u(java.lang.String):void");
    }

    public d v(long j16) throws IOException {
        C();
        a();
        this.f443018d.write(Long.toString(j16));
        return this;
    }

    public d y(Boolean bool) throws IOException {
        if (bool == null) {
            return q();
        }
        C();
        a();
        this.f443018d.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public d z(Number number) throws IOException {
        if (number == null) {
            return q();
        }
        C();
        String string = number.toString();
        if (this.f443022h || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            a();
            this.f443018d.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }
}
