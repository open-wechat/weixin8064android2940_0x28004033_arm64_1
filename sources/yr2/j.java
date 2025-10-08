package yr2;

import gl.z4;
import ht4.e0;

/* loaded from: classes7.dex */
public class j extends z4 {
    public static final e0 D = z4.initAutoDBInfo(z4.class);

    @Override // gl.z4, ht4.f0
    public e0 getDBInfo() {
        return D;
    }

    public String toString() {
        return this.field_ForcePushId + " " + this.field_UserName + " " + this.field_CreateTime + " " + this.field_ExpiredTime + " " + this.field_Status;
    }
}
