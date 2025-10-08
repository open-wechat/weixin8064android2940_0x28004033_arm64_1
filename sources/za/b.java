package za;

import com.google.gson.internal.t;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class b implements Closeable {

    /* renamed from: v, reason: collision with root package name */
    public static final char[] f442989v = ")]}'\n".toCharArray();

    /* renamed from: d, reason: collision with root package name */
    public final Reader f442990d;

    /* renamed from: o, reason: collision with root package name */
    public long f442998o;

    /* renamed from: p, reason: collision with root package name */
    public int f442999p;

    /* renamed from: q, reason: collision with root package name */
    public String f443000q;

    /* renamed from: r, reason: collision with root package name */
    public int[] f443001r;

    /* renamed from: t, reason: collision with root package name */
    public String[] f443003t;

    /* renamed from: u, reason: collision with root package name */
    public int[] f443004u;

    /* renamed from: e, reason: collision with root package name */
    public boolean f442991e = false;

    /* renamed from: f, reason: collision with root package name */
    public final char[] f442992f = new char[1024];

    /* renamed from: g, reason: collision with root package name */
    public int f442993g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f442994h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f442995i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f442996m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f442997n = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f443002s = 0 + 1;

    static {
        t.f26453a = new a();
    }

    public b(Reader reader) {
        int[] iArr = new int[32];
        this.f443001r = iArr;
        iArr[0] = 6;
        this.f443003t = new String[32];
        this.f443004u = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f442990d = reader;
    }

    public String A() throws IOException {
        String strD;
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 14) {
            strD = F();
        } else if (iF == 12) {
            strD = D('\'');
        } else {
            if (iF != 13) {
                throw new IllegalStateException("Expected a name but was " + I() + t());
            }
            strD = D('\"');
        }
        this.f442997n = 0;
        this.f443003t[this.f443002s - 1] = strD;
        return strD;
    }

    public final int B(boolean z16) throws IOException {
        int i16 = this.f442993g;
        int i17 = this.f442994h;
        while (true) {
            boolean z17 = true;
            if (i16 == i17) {
                this.f442993g = i16;
                if (!k(1)) {
                    if (!z16) {
                        return -1;
                    }
                    throw new EOFException("End of input" + t());
                }
                i16 = this.f442993g;
                i17 = this.f442994h;
            }
            int i18 = i16 + 1;
            char[] cArr = this.f442992f;
            char c16 = cArr[i16];
            if (c16 == '\n') {
                this.f442995i++;
                this.f442996m = i18;
            } else if (c16 != ' ' && c16 != '\r' && c16 != '\t') {
                if (c16 == '/') {
                    this.f442993g = i18;
                    if (i18 == i17) {
                        this.f442993g = i18 - 1;
                        boolean zK = k(2);
                        this.f442993g++;
                        if (!zK) {
                            return c16;
                        }
                    }
                    c();
                    int i19 = this.f442993g;
                    char c17 = cArr[i19];
                    if (c17 == '*') {
                        this.f442993g = i19 + 1;
                        while (true) {
                            if (this.f442993g + 2 > this.f442994h && !k(2)) {
                                z17 = false;
                                break;
                            }
                            int i26 = this.f442993g;
                            if (cArr[i26] != '\n') {
                                for (int i27 = 0; i27 < 2; i27++) {
                                    if (cArr[this.f442993g + i27] != "*/".charAt(i27)) {
                                        break;
                                    }
                                }
                                break;
                            }
                            this.f442995i++;
                            this.f442996m = i26 + 1;
                            this.f442993g++;
                        }
                        if (!z17) {
                            Q("Unterminated comment");
                            throw null;
                        }
                        i16 = this.f442993g + 2;
                        i17 = this.f442994h;
                    } else {
                        if (c17 != '/') {
                            return c16;
                        }
                        this.f442993g = i19 + 1;
                        N();
                        i16 = this.f442993g;
                        i17 = this.f442994h;
                    }
                } else {
                    if (c16 != '#') {
                        this.f442993g = i18;
                        return c16;
                    }
                    this.f442993g = i18;
                    c();
                    N();
                    i16 = this.f442993g;
                    i17 = this.f442994h;
                }
            }
            i16 = i18;
        }
    }

    public void C() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 7) {
            throw new IllegalStateException("Expected null but was " + I() + t());
        }
        this.f442997n = 0;
        int[] iArr = this.f443004u;
        int i16 = this.f443002s - 1;
        iArr[i16] = iArr[i16] + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        r10.f442993g = r8;
        r8 = (r8 - r3) - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r8 + 1) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r1 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        r1.append(r7, r3, r2 - r3);
        r10.f442993g = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String D(char r11) throws za.e {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r10.f442993g
            int r3 = r10.f442994h
        L6:
            r4 = r3
            r3 = r2
        L8:
            r5 = 16
            r6 = 1
            char[] r7 = r10.f442992f
            if (r2 >= r4) goto L5d
            int r8 = r2 + 1
            char r2 = r7[r2]
            if (r2 != r11) goto L29
            r10.f442993g = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L21
            java.lang.String r11 = new java.lang.String
            r11.<init>(r7, r3, r8)
            return r11
        L21:
            r1.append(r7, r3, r8)
            java.lang.String r11 = r1.toString()
            return r11
        L29:
            r9 = 92
            if (r2 != r9) goto L50
            r10.f442993g = r8
            int r8 = r8 - r3
            int r8 = r8 - r6
            if (r1 != 0) goto L41
            int r1 = r8 + 1
            int r1 = r1 * 2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r2.<init>(r1)
            r1 = r2
        L41:
            r1.append(r7, r3, r8)
            char r2 = r10.K()
            r1.append(r2)
            int r2 = r10.f442993g
            int r3 = r10.f442994h
            goto L6
        L50:
            r5 = 10
            if (r2 != r5) goto L5b
            int r2 = r10.f442995i
            int r2 = r2 + r6
            r10.f442995i = r2
            r10.f442996m = r8
        L5b:
            r2 = r8
            goto L8
        L5d:
            if (r1 != 0) goto L6d
            int r1 = r2 - r3
            int r1 = r1 * 2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            int r1 = java.lang.Math.max(r1, r5)
            r4.<init>(r1)
            r1 = r4
        L6d:
            int r4 = r2 - r3
            r1.append(r7, r3, r4)
            r10.f442993g = r2
            boolean r2 = r10.k(r6)
            if (r2 == 0) goto L7b
            goto L2
        L7b:
            java.lang.String r11 = "Unterminated string"
            r10.Q(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: za.b.D(char):java.lang.String");
    }

    public String E() throws IOException {
        String str;
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 10) {
            str = F();
        } else if (iF == 8) {
            str = D('\'');
        } else if (iF == 9) {
            str = D('\"');
        } else if (iF == 11) {
            str = this.f443000q;
            this.f443000q = null;
        } else if (iF == 15) {
            str = Long.toString(this.f442998o);
        } else {
            if (iF != 16) {
                throw new IllegalStateException("Expected a string but was " + I() + t());
            }
            str = new String(this.f442992f, this.f442993g, this.f442999p);
            this.f442993g += this.f442999p;
        }
        this.f442997n = 0;
        int[] iArr = this.f443004u;
        int i16 = this.f443002s - 1;
        iArr[i16] = iArr[i16] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004a, code lost:
    
        c();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String F() throws za.e {
        /*
            r7 = this;
            r0 = 0
            r1 = 0
        L2:
            r2 = r1
        L3:
            int r3 = r7.f442993g
            int r4 = r3 + r2
            int r5 = r7.f442994h
            char[] r6 = r7.f442992f
            if (r4 >= r5) goto L4e
            int r3 = r3 + r2
            char r3 = r6[r3]
            r4 = 9
            if (r3 == r4) goto L5a
            r4 = 10
            if (r3 == r4) goto L5a
            r4 = 12
            if (r3 == r4) goto L5a
            r4 = 13
            if (r3 == r4) goto L5a
            r4 = 32
            if (r3 == r4) goto L5a
            r4 = 35
            if (r3 == r4) goto L4a
            r4 = 44
            if (r3 == r4) goto L5a
            r4 = 47
            if (r3 == r4) goto L4a
            r4 = 61
            if (r3 == r4) goto L4a
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L5a
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L5a
            r4 = 58
            if (r3 == r4) goto L5a
            r4 = 59
            if (r3 == r4) goto L4a
            switch(r3) {
                case 91: goto L5a;
                case 92: goto L4a;
                case 93: goto L5a;
                default: goto L47;
            }
        L47:
            int r2 = r2 + 1
            goto L3
        L4a:
            r7.c()
            goto L5a
        L4e:
            int r3 = r6.length
            if (r2 >= r3) goto L5c
            int r3 = r2 + 1
            boolean r3 = r7.k(r3)
            if (r3 == 0) goto L5a
            goto L3
        L5a:
            r1 = r2
            goto L7a
        L5c:
            if (r0 != 0) goto L69
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r3 = 16
            int r3 = java.lang.Math.max(r2, r3)
            r0.<init>(r3)
        L69:
            int r3 = r7.f442993g
            r0.append(r6, r3, r2)
            int r3 = r7.f442993g
            int r3 = r3 + r2
            r7.f442993g = r3
            r2 = 1
            boolean r2 = r7.k(r2)
            if (r2 != 0) goto L2
        L7a:
            if (r0 != 0) goto L84
            java.lang.String r0 = new java.lang.String
            int r2 = r7.f442993g
            r0.<init>(r6, r2, r1)
            goto L8d
        L84:
            int r2 = r7.f442993g
            r0.append(r6, r2, r1)
            java.lang.String r0 = r0.toString()
        L8d:
            int r2 = r7.f442993g
            int r2 = r2 + r1
            r7.f442993g = r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: za.b.F():java.lang.String");
    }

    public c I() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        switch (iF) {
            case 1:
                return c.BEGIN_OBJECT;
            case 2:
                return c.END_OBJECT;
            case 3:
                return c.BEGIN_ARRAY;
            case 4:
                return c.END_ARRAY;
            case 5:
            case 6:
                return c.BOOLEAN;
            case 7:
                return c.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return c.STRING;
            case 12:
            case 13:
            case 14:
                return c.NAME;
            case 15:
            case 16:
                return c.NUMBER;
            case 17:
                return c.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void J(int i16) {
        int i17 = this.f443002s;
        int[] iArr = this.f443001r;
        if (i17 == iArr.length) {
            int i18 = i17 * 2;
            this.f443001r = Arrays.copyOf(iArr, i18);
            this.f443004u = Arrays.copyOf(this.f443004u, i18);
            this.f443003t = (String[]) Arrays.copyOf(this.f443003t, i18);
        }
        int[] iArr2 = this.f443001r;
        int i19 = this.f443002s;
        this.f443002s = i19 + 1;
        iArr2[i19] = i16;
    }

    public final char K() throws e {
        int i16;
        int i17;
        if (this.f442993g == this.f442994h && !k(1)) {
            Q("Unterminated escape sequence");
            throw null;
        }
        int i18 = this.f442993g;
        int i19 = i18 + 1;
        this.f442993g = i19;
        char[] cArr = this.f442992f;
        char c16 = cArr[i18];
        if (c16 == '\n') {
            this.f442995i++;
            this.f442996m = i19;
        } else if (c16 != '\"' && c16 != '\'' && c16 != '/' && c16 != '\\') {
            if (c16 == 'b') {
                return '\b';
            }
            if (c16 == 'f') {
                return '\f';
            }
            if (c16 == 'n') {
                return '\n';
            }
            if (c16 == 'r') {
                return '\r';
            }
            if (c16 == 't') {
                return '\t';
            }
            if (c16 != 'u') {
                Q("Invalid escape sequence");
                throw null;
            }
            if (i19 + 4 > this.f442994h && !k(4)) {
                Q("Unterminated escape sequence");
                throw null;
            }
            int i26 = this.f442993g;
            int i27 = i26 + 4;
            char c17 = 0;
            while (i26 < i27) {
                char c18 = cArr[i26];
                char c19 = (char) (c17 << 4);
                if (c18 < '0' || c18 > '9') {
                    if (c18 >= 'a' && c18 <= 'f') {
                        i16 = c18 - 'a';
                    } else {
                        if (c18 < 'A' || c18 > 'F') {
                            throw new NumberFormatException("\\u".concat(new String(cArr, this.f442993g, 4)));
                        }
                        i16 = c18 - 'A';
                    }
                    i17 = i16 + 10;
                } else {
                    i17 = c18 - '0';
                }
                c17 = (char) (c19 + i17);
                i26++;
            }
            this.f442993g += 4;
            return c17;
        }
        return c16;
    }

    public final void M(char c16) throws e {
        do {
            int i16 = this.f442993g;
            int i17 = this.f442994h;
            while (i16 < i17) {
                int i18 = i16 + 1;
                char c17 = this.f442992f[i16];
                if (c17 == c16) {
                    this.f442993g = i18;
                    return;
                }
                if (c17 == '\\') {
                    this.f442993g = i18;
                    K();
                    i16 = this.f442993g;
                    i17 = this.f442994h;
                } else {
                    if (c17 == '\n') {
                        this.f442995i++;
                        this.f442996m = i18;
                    }
                    i16 = i18;
                }
            }
            this.f442993g = i16;
        } while (k(1));
        Q("Unterminated string");
        throw null;
    }

    public final void N() {
        char c16;
        do {
            if (this.f442993g >= this.f442994h && !k(1)) {
                return;
            }
            int i16 = this.f442993g;
            int i17 = i16 + 1;
            this.f442993g = i17;
            c16 = this.f442992f[i16];
            if (c16 == '\n') {
                this.f442995i++;
                this.f442996m = i17;
                return;
            }
        } while (c16 != '\r');
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a1, code lost:
    
        c();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009b. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: za.b.P():void");
    }

    public final IOException Q(String str) throws e {
        throw new e(str + t());
    }

    public void a() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 3) {
            J(1);
            this.f443004u[this.f443002s - 1] = 0;
            this.f442997n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + I() + t());
        }
    }

    public void b() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 1) {
            J(3);
            this.f442997n = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + I() + t());
        }
    }

    public final void c() throws e {
        if (this.f442991e) {
            return;
        }
        Q("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f442997n = 0;
        this.f443001r[0] = 8;
        this.f443002s = 1;
        this.f442990d.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0208, code lost:
    
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x020e, code lost:
    
        if (q(r1) != false) goto L114;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x026c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d7  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int f() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: za.b.f():int");
    }

    public void i() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + I() + t());
        }
        int i16 = this.f443002s - 1;
        this.f443002s = i16;
        int[] iArr = this.f443004u;
        int i17 = i16 - 1;
        iArr[i17] = iArr[i17] + 1;
        this.f442997n = 0;
    }

    public void j() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + I() + t());
        }
        int i16 = this.f443002s - 1;
        this.f443002s = i16;
        this.f443003t[i16] = null;
        int[] iArr = this.f443004u;
        int i17 = i16 - 1;
        iArr[i17] = iArr[i17] + 1;
        this.f442997n = 0;
    }

    public final boolean k(int i16) throws IOException {
        int i17;
        int i18;
        int i19 = this.f442996m;
        int i26 = this.f442993g;
        this.f442996m = i19 - i26;
        int i27 = this.f442994h;
        char[] cArr = this.f442992f;
        if (i27 != i26) {
            int i28 = i27 - i26;
            this.f442994h = i28;
            System.arraycopy(cArr, i26, cArr, 0, i28);
        } else {
            this.f442994h = 0;
        }
        this.f442993g = 0;
        do {
            int i29 = this.f442994h;
            int i36 = this.f442990d.read(cArr, i29, cArr.length - i29);
            if (i36 == -1) {
                return false;
            }
            i17 = this.f442994h + i36;
            this.f442994h = i17;
            if (this.f442995i == 0 && (i18 = this.f442996m) == 0 && i17 > 0 && cArr[0] == '\ufeff') {
                this.f442993g++;
                this.f442996m = i18 + 1;
                i16++;
            }
        } while (i17 < i16);
        return true;
    }

    public boolean n() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        return (iF == 2 || iF == 4) ? false : true;
    }

    public final boolean q(char c16) throws e {
        if (c16 == '\t' || c16 == '\n' || c16 == '\f' || c16 == '\r' || c16 == ' ') {
            return false;
        }
        if (c16 != '#') {
            if (c16 == ',') {
                return false;
            }
            if (c16 != '/' && c16 != '=') {
                if (c16 == '{' || c16 == '}' || c16 == ':') {
                    return false;
                }
                if (c16 != ';') {
                    switch (c16) {
                        case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                        case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        c();
        return false;
    }

    public String t() {
        int i16 = this.f442995i + 1;
        int i17 = (this.f442993g - this.f442996m) + 1;
        StringBuilder sb6 = new StringBuilder(" at line ");
        sb6.append(i16);
        sb6.append(" column ");
        sb6.append(i17);
        sb6.append(" path ");
        StringBuilder sb7 = new StringBuilder("$");
        int i18 = this.f443002s;
        for (int i19 = 0; i19 < i18; i19++) {
            int i26 = this.f443001r[i19];
            if (i26 == 1 || i26 == 2) {
                sb7.append('[');
                sb7.append(this.f443004u[i19]);
                sb7.append(']');
            } else if (i26 == 3 || i26 == 4 || i26 == 5) {
                sb7.append('.');
                String str = this.f443003t[i19];
                if (str != null) {
                    sb7.append(str);
                }
            }
        }
        sb6.append(sb7.toString());
        return sb6.toString();
    }

    public String toString() {
        return b.class.getSimpleName() + t();
    }

    public boolean u() throws IOException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 5) {
            this.f442997n = 0;
            int[] iArr = this.f443004u;
            int i16 = this.f443002s - 1;
            iArr[i16] = iArr[i16] + 1;
            return true;
        }
        if (iF != 6) {
            throw new IllegalStateException("Expected a boolean but was " + I() + t());
        }
        this.f442997n = 0;
        int[] iArr2 = this.f443004u;
        int i17 = this.f443002s - 1;
        iArr2[i17] = iArr2[i17] + 1;
        return false;
    }

    public double v() throws IOException, NumberFormatException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            this.f442997n = 0;
            int[] iArr = this.f443004u;
            int i16 = this.f443002s - 1;
            iArr[i16] = iArr[i16] + 1;
            return this.f442998o;
        }
        if (iF == 16) {
            this.f443000q = new String(this.f442992f, this.f442993g, this.f442999p);
            this.f442993g += this.f442999p;
        } else if (iF == 8 || iF == 9) {
            this.f443000q = D(iF == 8 ? '\'' : '\"');
        } else if (iF == 10) {
            this.f443000q = F();
        } else if (iF != 11) {
            throw new IllegalStateException("Expected a double but was " + I() + t());
        }
        this.f442997n = 11;
        double d16 = Double.parseDouble(this.f443000q);
        if (!this.f442991e && (Double.isNaN(d16) || Double.isInfinite(d16))) {
            throw new e("JSON forbids NaN and infinities: " + d16 + t());
        }
        this.f443000q = null;
        this.f442997n = 0;
        int[] iArr2 = this.f443004u;
        int i17 = this.f443002s - 1;
        iArr2[i17] = iArr2[i17] + 1;
        return d16;
    }

    public int y() throws IOException, NumberFormatException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            long j16 = this.f442998o;
            int i16 = (int) j16;
            if (j16 != i16) {
                throw new NumberFormatException("Expected an int but was " + this.f442998o + t());
            }
            this.f442997n = 0;
            int[] iArr = this.f443004u;
            int i17 = this.f443002s - 1;
            iArr[i17] = iArr[i17] + 1;
            return i16;
        }
        if (iF == 16) {
            this.f443000q = new String(this.f442992f, this.f442993g, this.f442999p);
            this.f442993g += this.f442999p;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                throw new IllegalStateException("Expected an int but was " + I() + t());
            }
            if (iF == 10) {
                this.f443000q = F();
            } else {
                this.f443000q = D(iF == 8 ? '\'' : '\"');
            }
            try {
                int i18 = Integer.parseInt(this.f443000q);
                this.f442997n = 0;
                int[] iArr2 = this.f443004u;
                int i19 = this.f443002s - 1;
                iArr2[i19] = iArr2[i19] + 1;
                return i18;
            } catch (NumberFormatException unused) {
            }
        }
        this.f442997n = 11;
        double d16 = Double.parseDouble(this.f443000q);
        int i26 = (int) d16;
        if (i26 != d16) {
            throw new NumberFormatException("Expected an int but was " + this.f443000q + t());
        }
        this.f443000q = null;
        this.f442997n = 0;
        int[] iArr3 = this.f443004u;
        int i27 = this.f443002s - 1;
        iArr3[i27] = iArr3[i27] + 1;
        return i26;
    }

    public long z() throws IOException, NumberFormatException {
        int iF = this.f442997n;
        if (iF == 0) {
            iF = f();
        }
        if (iF == 15) {
            this.f442997n = 0;
            int[] iArr = this.f443004u;
            int i16 = this.f443002s - 1;
            iArr[i16] = iArr[i16] + 1;
            return this.f442998o;
        }
        if (iF == 16) {
            this.f443000q = new String(this.f442992f, this.f442993g, this.f442999p);
            this.f442993g += this.f442999p;
        } else {
            if (iF != 8 && iF != 9 && iF != 10) {
                throw new IllegalStateException("Expected a long but was " + I() + t());
            }
            if (iF == 10) {
                this.f443000q = F();
            } else {
                this.f443000q = D(iF == 8 ? '\'' : '\"');
            }
            try {
                long j16 = Long.parseLong(this.f443000q);
                this.f442997n = 0;
                int[] iArr2 = this.f443004u;
                int i17 = this.f443002s - 1;
                iArr2[i17] = iArr2[i17] + 1;
                return j16;
            } catch (NumberFormatException unused) {
            }
        }
        this.f442997n = 11;
        double d16 = Double.parseDouble(this.f443000q);
        long j17 = (long) d16;
        if (j17 != d16) {
            throw new NumberFormatException("Expected a long but was " + this.f443000q + t());
        }
        this.f443000q = null;
        this.f442997n = 0;
        int[] iArr3 = this.f443004u;
        int i18 = this.f443002s - 1;
        iArr3[i18] = iArr3[i18] + 1;
        return j17;
    }
}
