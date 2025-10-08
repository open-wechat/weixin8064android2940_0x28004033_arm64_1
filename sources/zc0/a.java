package zc0;

import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import gl.d4;

/* loaded from: classes10.dex */
public class a implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f443466a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f443467b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f443468c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f443469d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f443470e;

    static {
        Binding binding = new Binding();
        f443466a = binding;
        a aVar = new a();
        f443467b = aVar;
        Field field = new Field("businessType", aVar, 1, false, true);
        f443468c = field;
        ColumnType columnType = ColumnType.Integer;
        ColumnDef columnDef = new ColumnDef(field, columnType);
        columnDef.constraint(new ColumnConstraint().primaryKey());
        binding.addColumnDef(columnDef);
        Field field2 = new Field(d4.COL_UPDATETIME, aVar, 2, false, false);
        f443469d = field2;
        binding.addColumnDef(new ColumnDef(field2, columnType));
        Field field3 = new Field("recordItems", aVar, 3, false, false);
        f443470e = field3;
        binding.addColumnDef(new ColumnDef(field3, ColumnType.BLOB));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f443468c, f443469d, f443470e};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f443466a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        b bVar = (b) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            preparedStatement.bindInteger(bVar.f443471a, i16);
            return;
        }
        if (fieldId == 2) {
            preparedStatement.bindInteger(bVar.f443472b, i16);
            return;
        }
        if (fieldId != 3) {
            return;
        }
        byte[] bArr = bVar.f443473c;
        if (bArr != null) {
            preparedStatement.bindBLOB(bArr, i16);
        } else {
            preparedStatement.bindNull(i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return b.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        b bVar = (b) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId == 1) {
                bVar.f443471a = preparedStatement.getInt(i16);
            } else if (fieldId == 2) {
                bVar.f443472b = preparedStatement.getInt(i16);
            } else if (fieldId == 3 && preparedStatement.getColumnType(i16) != ColumnType.Null) {
                bVar.f443473c = preparedStatement.getBLOB(i16);
            }
            i16++;
        }
        return bVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
