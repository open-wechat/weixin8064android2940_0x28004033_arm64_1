package yx2;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kt4.e;
import lt4.i0;

/* loaded from: classes7.dex */
public class a extends f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final i0 f440239h;

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.a f440240i;

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.a f440241m;

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.a f440242n;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.a f440243o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f440244p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f440245q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f440246r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f440247s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f440248t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f440249u;

    /* renamed from: v, reason: collision with root package name */
    public static final e0 f440250v;

    /* renamed from: w, reason: collision with root package name */
    public static final e f440251w;
    public String field_CommHashUserName;
    public String field_HardCodeHashUserName;
    public String field_HashUserName;
    public String field_UserName;

    /* renamed from: d, reason: collision with root package name */
    public boolean f440252d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f440253e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f440254f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f440255g = true;

    static {
        i0 i0Var = new i0("HashUserNameMap");
        f440239h = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        f440240i = new lt4.a("UserName", "string", tableName, "");
        f440241m = new lt4.a("HashUserName", "string", tableName, "");
        f440242n = new lt4.a("CommHashUserName", "string", tableName, "");
        f440243o = new lt4.a("HardCodeHashUserName", "string", tableName, "");
        f440244p = new String[0];
        f440245q = -202022634;
        f440246r = -2124511164;
        f440247s = 971458928;
        f440248t = -211304996;
        f440249u = 108705909;
        f440250v = initAutoDBInfo(a.class);
        f440251w = new e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "UserName";
        e0Var.f264828d.put("UserName", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "UserName";
        e0Var.f264827c[1] = "HashUserName";
        e0Var.f264828d.put("HashUserName", "TEXT");
        e0Var.f264827c[2] = "CommHashUserName";
        e0Var.f264828d.put("CommHashUserName", "TEXT");
        e0Var.f264827c[3] = "HardCodeHashUserName";
        e0Var.f264828d.put("HardCodeHashUserName", "TEXT");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " UserName TEXT PRIMARY KEY ,  HashUserName TEXT,  CommHashUserName TEXT,  HardCodeHashUserName TEXT";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    @Override // ht4.f0
    public void convertFrom(Cursor cursor) {
        String[] columnNames = cursor.getColumnNames();
        if (columnNames == null) {
            return;
        }
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            int iHashCode = columnNames[i16].hashCode();
            if (f440245q == iHashCode) {
                try {
                    this.field_UserName = cursor.getString(i16);
                    this.f440252d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseHashUserNameMap", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f440246r == iHashCode) {
                try {
                    this.field_HashUserName = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseHashUserNameMap", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f440247s == iHashCode) {
                try {
                    this.field_CommHashUserName = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseHashUserNameMap", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f440248t == iHashCode) {
                try {
                    this.field_HardCodeHashUserName = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseHashUserNameMap", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f440249u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f440252d) {
            contentValues.put("UserName", this.field_UserName);
        }
        if (this.f440253e) {
            contentValues.put("HashUserName", this.field_HashUserName);
        }
        if (this.f440254f) {
            contentValues.put("CommHashUserName", this.field_CommHashUserName);
        }
        if (this.f440255g) {
            contentValues.put("HardCodeHashUserName", this.field_HardCodeHashUserName);
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            m2.e("MicroMsg.SDK.BaseHashUserNameMap", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HashUserNameMap ( ");
        e0 e0Var = f440250v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f440244p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseHashUserNameMap", "createTableSql %s", str2);
            i0Var.i("HashUserNameMap", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "HashUserNameMap", i0Var)) {
            m2.j("MicroMsg.SDK.BaseHashUserNameMap", "updateTableSql %s", str3);
            i0Var.i("HashUserNameMap", str3);
        }
        m2.j("MicroMsg.SDK.BaseHashUserNameMap", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f440250v;
    }

    @Override // ht4.f0
    public e getObserverOwner() {
        return f440251w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_UserName;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f440239h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f440239h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("UserName")) {
            this.field_UserName = contentValues.getAsString("UserName");
            if (z16) {
                this.f440252d = true;
            }
        }
        if (contentValues.containsKey("HashUserName")) {
            this.field_HashUserName = contentValues.getAsString("HashUserName");
            if (z16) {
                this.f440253e = true;
            }
        }
        if (contentValues.containsKey("CommHashUserName")) {
            this.field_CommHashUserName = contentValues.getAsString("CommHashUserName");
            if (z16) {
                this.f440254f = true;
            }
        }
        if (contentValues.containsKey("HardCodeHashUserName")) {
            this.field_HardCodeHashUserName = contentValues.getAsString("HardCodeHashUserName");
            if (z16) {
                this.f440255g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
