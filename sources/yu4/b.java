package yu4;

import android.database.sqlite.SQLiteClosable;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.g3;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes10.dex */
public abstract class b extends SQLiteClosable {

    /* renamed from: d, reason: collision with root package name */
    public SparseArray f439799d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f439800e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f439801f;

    /* renamed from: g, reason: collision with root package name */
    public a f439802g;

    public b(boolean z16) {
    }

    public void a(int i16, int i17) {
        if (i17 != 0) {
            m2.e("MicroMsg.CursorDataWindow", "newcursor rowEnd with error %d rowNum : %d", Integer.valueOf(i17), Integer.valueOf(i16));
            this.f439799d.remove(i16);
            return;
        }
        a aVar = this.f439802g;
        if (aVar != null) {
            Object key = aVar.getKey();
            this.f439800e.put(key, this.f439802g);
            this.f439799d.put(i16, key);
        }
    }

    public void b(int i16) {
        j jVar = ((h) this).f439816h.f439824m;
        this.f439802g = jVar != null ? ((g3) ((l) jVar).f439829a).f195523c.j() : null;
    }

    public boolean n0(Object obj) {
        boolean z16 = obj instanceof Object[];
        HashMap map = this.f439800e;
        if (z16) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length == 1) {
                return map != null && map.containsKey(objArr[0]);
            }
        }
        return map != null && map.containsKey(obj);
    }

    @Override // android.database.sqlite.SQLiteClosable
    public void onAllReferencesReleased() {
        m2.j("MicroMsg.CursorDataWindow", "clearData", null);
        this.f439799d.clear();
        this.f439800e.clear();
    }
}
