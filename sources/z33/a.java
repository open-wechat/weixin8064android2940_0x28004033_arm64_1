package z33;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes8.dex */
public class a extends f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final e0 H;
    public static final kt4.e I;

    /* renamed from: s */
    public static final i0 f441360s;

    /* renamed from: t */
    public static final String[] f441361t;

    /* renamed from: u */
    public static final int f441362u;

    /* renamed from: v */
    public static final int f441363v;

    /* renamed from: w */
    public static final int f441364w;

    /* renamed from: x */
    public static final int f441365x;

    /* renamed from: y */
    public static final int f441366y;

    /* renamed from: z */
    public static final int f441367z;
    public long field_lastUseTime;
    public String field_md5;
    public String field_originalName;
    public String field_patchId;
    public String field_pkgId;
    public String field_pkgPath;
    public int field_pkgType;
    public String field_unZipPath;
    public long field_updateTime;
    public String field_url;
    public String field_version;
    public String field_wxaPkgPath;

    /* renamed from: d */
    public boolean f441368d = true;

    /* renamed from: e */
    public boolean f441369e = true;

    /* renamed from: f */
    public boolean f441370f = true;

    /* renamed from: g */
    public boolean f441371g = true;

    /* renamed from: h */
    public boolean f441372h = true;

    /* renamed from: i */
    public boolean f441373i = true;

    /* renamed from: m */
    public boolean f441374m = true;

    /* renamed from: n */
    public boolean f441375n = true;

    /* renamed from: o */
    public boolean f441376o = true;

    /* renamed from: p */
    public boolean f441377p = true;

    /* renamed from: q */
    public boolean f441378q = true;

    /* renamed from: r */
    public boolean f441379r = true;

    static {
        i0 i0Var = new i0("MagicPkgInfo");
        f441360s = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f441361t = new String[0];
        f441362u = 106723335;
        f441363v = -517880815;
        f441364w = -1200238067;
        f441365x = -517738714;
        f441366y = -791595133;
        f441367z = -295931082;
        A = 351608024;
        B = 116079;
        C = 107902;
        D = 1736147326;
        E = -1360790959;
        F = 2137794556;
        G = 108705909;
        H = initAutoDBInfo(a.class);
        I = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[12];
        String[] strArr = new String[13];
        e0Var.f264827c = strArr;
        strArr[0] = "pkgId";
        e0Var.f264828d.put("pkgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "pkgId";
        e0Var.f264827c[1] = "pkgPath";
        e0Var.f264828d.put("pkgPath", "TEXT");
        e0Var.f264827c[2] = "unZipPath";
        e0Var.f264828d.put("unZipPath", "TEXT");
        e0Var.f264827c[3] = "pkgType";
        e0Var.f264828d.put("pkgType", "INTEGER");
        e0Var.f264827c[4] = "patchId";
        e0Var.f264828d.put("patchId", "TEXT");
        e0Var.f264827c[5] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[6] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "TEXT");
        e0Var.f264827c[7] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[8] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[9] = "lastUseTime";
        e0Var.f264828d.put("lastUseTime", "LONG");
        e0Var.f264827c[10] = "wxaPkgPath";
        e0Var.f264828d.put("wxaPkgPath", "TEXT");
        e0Var.f264827c[11] = "originalName";
        e0Var.f264828d.put("originalName", "TEXT");
        e0Var.f264827c[12] = "rowid";
        e0Var.f264829e = " pkgId TEXT PRIMARY KEY ,  pkgPath TEXT,  unZipPath TEXT,  pkgType INTEGER,  patchId TEXT,  updateTime LONG,  version TEXT,  url TEXT,  md5 TEXT,  lastUseTime LONG,  wxaPkgPath TEXT,  originalName TEXT";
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
            if (f441362u == iHashCode) {
                try {
                    this.field_pkgId = cursor.getString(i16);
                    this.f441368d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f441363v == iHashCode) {
                try {
                    this.field_pkgPath = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f441364w == iHashCode) {
                try {
                    this.field_unZipPath = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f441365x == iHashCode) {
                try {
                    this.field_pkgType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f441366y == iHashCode) {
                try {
                    this.field_patchId = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f441367z == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_version = cursor.getString(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_lastUseTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_wxaPkgPath = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_originalName = cursor.getString(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseMagicPkgInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (G == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f441368d) {
            contentValues.put("pkgId", this.field_pkgId);
        }
        if (this.f441369e) {
            contentValues.put("pkgPath", this.field_pkgPath);
        }
        if (this.f441370f) {
            contentValues.put("unZipPath", this.field_unZipPath);
        }
        if (this.f441371g) {
            contentValues.put("pkgType", Integer.valueOf(this.field_pkgType));
        }
        if (this.f441372h) {
            contentValues.put("patchId", this.field_patchId);
        }
        if (this.f441373i) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f441374m) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.field_version);
        }
        if (this.f441375n) {
            contentValues.put("url", this.field_url);
        }
        if (this.f441376o) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f441377p) {
            contentValues.put("lastUseTime", Long.valueOf(this.field_lastUseTime));
        }
        if (this.f441378q) {
            contentValues.put("wxaPkgPath", this.field_wxaPkgPath);
        }
        if (this.f441379r) {
            contentValues.put("originalName", this.field_originalName);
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
            m2.e("MicroMsg.SDK.BaseMagicPkgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MagicPkgInfo ( ");
        e0 e0Var = H;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f441361t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseMagicPkgInfo", "createTableSql %s", str2);
            i0Var.i("MagicPkgInfo", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "MagicPkgInfo", i0Var)) {
            m2.j("MicroMsg.SDK.BaseMagicPkgInfo", "updateTableSql %s", str3);
            i0Var.i("MagicPkgInfo", str3);
        }
        m2.j("MicroMsg.SDK.BaseMagicPkgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return H;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return I;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_pkgId;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f441360s;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f441360s.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("pkgId")) {
            this.field_pkgId = contentValues.getAsString("pkgId");
            if (z16) {
                this.f441368d = true;
            }
        }
        if (contentValues.containsKey("pkgPath")) {
            this.field_pkgPath = contentValues.getAsString("pkgPath");
            if (z16) {
                this.f441369e = true;
            }
        }
        if (contentValues.containsKey("unZipPath")) {
            this.field_unZipPath = contentValues.getAsString("unZipPath");
            if (z16) {
                this.f441370f = true;
            }
        }
        if (contentValues.containsKey("pkgType")) {
            this.field_pkgType = contentValues.getAsInteger("pkgType").intValue();
            if (z16) {
                this.f441371g = true;
            }
        }
        if (contentValues.containsKey("patchId")) {
            this.field_patchId = contentValues.getAsString("patchId");
            if (z16) {
                this.f441372h = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f441373i = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            if (z16) {
                this.f441374m = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f441375n = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f441376o = true;
            }
        }
        if (contentValues.containsKey("lastUseTime")) {
            this.field_lastUseTime = contentValues.getAsLong("lastUseTime").longValue();
            if (z16) {
                this.f441377p = true;
            }
        }
        if (contentValues.containsKey("wxaPkgPath")) {
            this.field_wxaPkgPath = contentValues.getAsString("wxaPkgPath");
            if (z16) {
                this.f441378q = true;
            }
        }
        if (contentValues.containsKey("originalName")) {
            this.field_originalName = contentValues.getAsString("originalName");
            if (z16) {
                this.f441379r = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
