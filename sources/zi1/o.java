package zi1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import yv1.a1;
import yv1.i1;

/* loaded from: classes10.dex */
public class o implements a, a1, BluetoothAdapter.LeScanCallback {

    /* renamed from: w, reason: collision with root package name */
    public static boolean f444978w;

    /* renamed from: x, reason: collision with root package name */
    public static boolean f444979x;

    /* renamed from: d, reason: collision with root package name */
    public final c f444980d;

    /* renamed from: e, reason: collision with root package name */
    public final a f444981e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f444982f;

    /* renamed from: h, reason: collision with root package name */
    public final BluetoothAdapter f444984h;

    /* renamed from: i, reason: collision with root package name */
    public final q3 f444985i;

    /* renamed from: g, reason: collision with root package name */
    public boolean f444983g = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f444986m = true;

    /* renamed from: n, reason: collision with root package name */
    public int f444987n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f444988o = "";

    /* renamed from: p, reason: collision with root package name */
    public d f444989p = null;

    /* renamed from: q, reason: collision with root package name */
    public final Map f444990q = new ConcurrentHashMap();

    /* renamed from: r, reason: collision with root package name */
    public final e4 f444991r = new e4(i1.a().f439917b.getSerialTag(), (d4) new f(this), true);

    /* renamed from: s, reason: collision with root package name */
    public final e4 f444992s = new e4(i1.a().f439917b.getSerialTag(), (d4) new g(this), true);

    /* renamed from: t, reason: collision with root package name */
    public final e4 f444993t = new e4(i1.a().f439917b.getSerialTag(), (d4) new h(this), true);

    /* renamed from: u, reason: collision with root package name */
    public final e4 f444994u = new e4(i1.a().f439917b.getSerialTag(), (d4) new i(this), true);

    /* renamed from: v, reason: collision with root package name */
    public final e4 f444995v = new e4(i1.a().f439917b.getSerialTag(), (d4) new j(this), true);

    public o(a aVar) {
        if (aVar == null) {
            throw new NullPointerException("aCallback is null");
        }
        this.f444982f = new HashSet();
        this.f444980d = new c(this);
        this.f444981e = aVar;
        this.f444985i = new q3(i1.a().f439917b.getSerialTag());
        this.f444984h = ((BluetoothManager) a3.f181960a.getSystemService("bluetooth")).getAdapter();
    }

    @Override // yv1.a1
    public void a(int i16, String str) {
        m2.e("MicroMsg.exdevice.IBeaconServer", "------onScanError------ error code = %s, error msg = %s", Integer.valueOf(i16), str);
    }

    @Override // yv1.a1
    public void b(String str, String str2, int i16, int i17, byte[] bArr) {
        ew1.i.a(bArr);
        if (i16 != 0) {
            return;
        }
        d dVar = new d();
        if (dVar.a(bArr)) {
            UUID uuidJ = ew1.i.j(dVar.f444960b.f444997c);
            if (uuidJ == null) {
                m2.e("MicroMsg.exdevice.IBeaconServer", "parse UUID from byte array failed!!!", null);
            } else if (this.f444982f.contains(uuidJ)) {
                if (this.f444986m) {
                    this.f444988o = str;
                }
                this.f444985i.post(new m(this, i17, str, dVar));
            }
        }
    }

    @Override // yv1.a1
    public void c(int i16) {
        if (i16 != 0) {
            return;
        }
        e();
    }

    @Override // zi1.a
    public void d(double d16, b bVar) {
        String strA = ew1.i.a(bVar.f444954a.f444960b.f444997c);
        if (strA.length() >= 32) {
            strA = strA.substring(0, 8) + "-" + strA.substring(8, 12) + "-" + strA.substring(12, 16) + "-" + strA.substring(16, 20) + "-" + strA.substring(20);
        }
        String str = strA + ((int) bVar.f444954a.f444960b.f444998d) + ((int) bVar.f444954a.f444960b.f444999e);
        Map map = this.f444990q;
        boolean zContainsKey = ((ConcurrentHashMap) map).containsKey(str);
        a aVar = this.f444981e;
        if (zContainsKey) {
            long jLongValue = ((Long) ((ConcurrentHashMap) map).get(str)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 500) {
                ((ConcurrentHashMap) map).put(str, Long.valueOf(jCurrentTimeMillis));
                aVar.d(d16, bVar);
                return;
            }
            return;
        }
        ((ConcurrentHashMap) map).put(str, Long.valueOf(System.currentTimeMillis()));
        aVar.d(d16, bVar);
        m2.j("MicroMsg.exdevice.IBeaconServer", "[shakezb]onRangingCallback,uuid = " + strA + ",major = " + ((int) bVar.f444954a.f444960b.f444998d) + ",minor = " + (bVar.f444954a.f444960b.f444999e & 65535), null);
    }

    public final void e() {
        BluetoothAdapter bluetoothAdapter;
        ((ConcurrentHashMap) this.f444990q).clear();
        f444978w = false;
        e4 e4Var = this.f444994u;
        if (!e4Var.e()) {
            e4Var.d();
        }
        e4 e4Var2 = this.f444993t;
        if (!e4Var2.e()) {
            e4Var2.d();
        }
        e4 e4Var3 = this.f444992s;
        if (!e4Var3.e()) {
            e4Var3.d();
        }
        e4 e4Var4 = this.f444991r;
        if (!e4Var4.e()) {
            e4Var4.d();
        }
        e4 e4Var5 = this.f444995v;
        if (!e4Var5.e()) {
            e4Var5.d();
        }
        if (!this.f444983g || (bluetoothAdapter = this.f444984h) == null) {
            return;
        }
        if (bluetoothAdapter != null) {
            bluetoothAdapter.stopLeScan(this);
        }
        this.f444983g = false;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        d dVar = new d();
        if (dVar.a(bArr)) {
            UUID uuidJ = ew1.i.j(dVar.f444960b.f444997c);
            if (uuidJ == null) {
                m2.e("MicroMsg.exdevice.IBeaconServer", "parse UUID from byte array failed!!!", null);
                return;
            }
            if (this.f444982f.contains(uuidJ)) {
                if (this.f444986m) {
                    this.f444987n = i16;
                    this.f444989p = dVar;
                    e4 e4Var = this.f444991r;
                    if (e4Var.e()) {
                        e4Var.c(2000L, 2000L);
                    }
                    this.f444986m = false;
                }
                this.f444985i.post(new n(this, i16, bluetoothDevice, dVar));
            }
        }
    }
}
