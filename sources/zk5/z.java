package zk5;

/* loaded from: classes12.dex */
public abstract class z {
    public static w a(int i16, u uVar, di5.l lVar, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        int i18 = i17 & 2;
        u uVar2 = u.SUSPEND;
        if (i18 != 0) {
            uVar = uVar2;
        }
        if ((i17 & 4) != 0) {
            lVar = null;
        }
        int i19 = 1;
        if (i16 == -2) {
            if (uVar == uVar2) {
                w.f445998o1.getClass();
                i19 = v.f445997b;
            }
            return new r(i19, uVar, lVar);
        }
        if (i16 != -1) {
            return i16 != 0 ? i16 != Integer.MAX_VALUE ? (i16 == 1 && uVar == u.DROP_OLDEST) ? new l0(lVar) : new r(i16, uVar, lVar) : new m0(lVar) : uVar == uVar2 ? new v0(lVar) : new r(1, uVar, lVar);
        }
        if (uVar == uVar2) {
            return new l0(lVar);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }
}
