package yv0;

import com.tencent.mm.storage.t6;

/* loaded from: classes7.dex */
public abstract class v {
    public static long a(String str, long j16) {
        t6 t6VarS0;
        long j17 = (str == null || (t6VarS0 = w.da().S0(str)) == null) ? 0L : t6VarS0.field_createTime + 1;
        long j18 = j16 * 1000;
        return j17 > j18 ? j17 : j18;
    }
}
