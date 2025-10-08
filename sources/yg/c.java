package yg;

import java.util.Comparator;

/* loaded from: classes11.dex */
public class c implements Comparator {
    public c(g gVar) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        if (r4 > 0) goto L15;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compare(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            yg.o2 r9 = (yg.o2) r9
            yg.o2 r10 = (yg.o2) r10
            yg.d3 r0 = r9.f436476c
            r1 = 0
            if (r0 == 0) goto L45
            yg.d3 r2 = r10.f436476c
            if (r2 != 0) goto Le
            goto L45
        Le:
            yg.f r0 = (yg.f) r0
            yg.f r2 = (yg.f) r2
            int r9 = r0.f436368h
            r10 = -1
            r3 = 1
            if (r9 != r3) goto L1c
            int r4 = r2.f436368h
            if (r4 == r3) goto L26
        L1c:
            if (r9 != r3) goto L20
        L1e:
            r1 = r3
            goto L62
        L20:
            int r9 = r2.f436368h
            if (r9 != r3) goto L26
        L24:
            r1 = r10
            goto L62
        L26:
            yg.x2 r9 = r0.f436367g
            java.lang.Number r9 = r9.f436542a
            java.lang.Long r9 = (java.lang.Long) r9
            long r4 = r9.longValue()
            yg.x2 r9 = r2.f436367g
            java.lang.Number r9 = r9.f436542a
            java.lang.Long r9 = (java.lang.Long) r9
            long r6 = r9.longValue()
            long r4 = r4 - r6
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 != 0) goto L42
            goto L62
        L42:
            if (r9 <= 0) goto L1e
            goto L24
        L45:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "delta should not be null: "
            r0.<init>(r2)
            r0.append(r9)
            java.lang.String r9 = " vs "
            r0.append(r9)
            r0.append(r10)
            java.lang.String r9 = r0.toString()
            java.lang.String r10 = "Matrix.battery.AbsTaskMonitorFeature"
            java.lang.Object[] r0 = new java.lang.Object[r1]
            vi.j.f(r10, r9, r0)
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yg.c.compare(java.lang.Object, java.lang.Object):int");
    }
}
