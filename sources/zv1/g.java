package zv1;

import android.database.Cursor;
import ht4.i0;
import ht4.l0;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class g extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f447621e = {l0.getCreateSQLs(f.f447620x, "HardIotDeviceInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f447622d;

    public g(i0 i0Var) {
        super(i0Var, f.f447620x, "HardIotDeviceInfo", null);
        this.f447622d = i0Var;
    }

    public List x0() {
        LinkedList linkedList = new LinkedList();
        Cursor all = getAll();
        if (all != null && all.moveToFirst()) {
            do {
                f fVar = new f();
                fVar.convertFrom(all);
                linkedList.add(fVar);
            } while (all.moveToNext());
        }
        if (all != null) {
            all.close();
        }
        return linkedList;
    }
}
