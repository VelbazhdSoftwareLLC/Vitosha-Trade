package eu.veldsoft.vitosha.trade;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.provider.BaseColumns;

import java.util.logging.Logger;

/**
 * Database helper class.
 *
 * @author Todor Balabanov
 */
class ForecastDatabaseHelper extends SQLiteOpenHelper {
    /**
     * Database integer version.
     */
    public static final int DATABASE_VERSION = 1;

    /**
     * Database file name.
     */
    public static final String DATABASE_NAME = "Forecast.db";

    /**
     * Drop series table SQL pattern.
     */
    static final String SQL_DELETE_SERIES =
            "DROP TABLE IF EXISTS " + SeriesColumns.TABLE_NAME;

    /**
     * Drop rates table SQL pattern.
     */
    static final String SQL_DELETE_RATES = "DROP TABLE IF EXISTS "
            + RatesColumns.TABLE_NAME;

    /**
     * Drop rates table SQL pattern.
     */
    static final String SQL_DELETE_ANNS = "DROP TABLE IF EXISTS "
            + ANNsColumns.TABLE_NAME;

    /**
     * Logger instance.
     */
    private static final Logger LOGGER = Logger.getLogger(ForecastDatabaseHelper.class.getName());

    /**
     * Create series table SQL pattern.
     */
    private static final String SQL_CREATE_SERIES = "CREATE TABLE "
            + SeriesColumns.TABLE_NAME + " ("
            + SeriesColumns.COLUMN_NAME_SYMBOL + " TEXT NOT NULL, "
            + SeriesColumns.COLUMN_NAME_PERIOD + " INTEGER NOT NULL, "
            + "PRIMARY KEY ("
            + SeriesColumns.COLUMN_NAME_SYMBOL + ", "
            + SeriesColumns.COLUMN_NAME_PERIOD + "))";

    /**
     * Create rates table SQL pattern.
     */
    private static final String SQL_CREATE_RATES = "CREATE TABLE "
            + RatesColumns.TABLE_NAME + " ("
            + RatesColumns._ID + " INTEGER PRIMARY KEY,"
            + RatesColumns.COLUMN_NAME_SYMBOL + " TEXT, "
            + RatesColumns.COLUMN_NAME_PERIOD + " INTEGER, "
            + RatesColumns.COLUMN_NAME_TIME + " TEXT, "
            + RatesColumns.COLUMN_NAME_OPEN + " TEXT, "
            + RatesColumns.COLUMN_NAME_LOW + " TEXT, "
            + RatesColumns.COLUMN_NAME_HIGH + " TEXT, "
            + RatesColumns.COLUMN_NAME_CLOSE + " TEXT, "
            + RatesColumns.COLUMN_NAME_VOLUME + " TEXT, FOREIGN KEY ("
            + RatesColumns.COLUMN_NAME_SYMBOL + ", "
            + RatesColumns.COLUMN_NAME_PERIOD + ") REFERENCES "
            + SeriesColumns.TABLE_NAME + "(" + SeriesColumns.COLUMN_NAME_SYMBOL
            + ", " + SeriesColumns.COLUMN_NAME_PERIOD + "))";

    /**
     * Create ANNs table SQL pattern.
     */
    private static final String SQL_CREATE_ANNS = "CREATE TABLE "
            + ANNsColumns.TABLE_NAME + " ("
            + ANNsColumns._ID + " INTEGER PRIMARY KEY,"
            + ANNsColumns.COLUMN_NAME_SYMBOL + " TEXT, "
            + ANNsColumns.COLUMN_NAME_PERIOD + " INTEGER, "
            + ANNsColumns.COLUMN_NAME_NEURONS + " TEXT, "
            + ANNsColumns.COLUMN_NAME_ACTIVITIES + " TEXT, "
            + ANNsColumns.COLUMN_NAME_WEIGHTS + " TEXT, FOREIGN KEY ("
            + ANNsColumns.COLUMN_NAME_SYMBOL + ", "
            + ANNsColumns.COLUMN_NAME_PERIOD + ") REFERENCES "
            + SeriesColumns.TABLE_NAME + "(" + SeriesColumns.COLUMN_NAME_SYMBOL
            + ", " + SeriesColumns.COLUMN_NAME_PERIOD + "))";

    /**
     * Constructor.
     *
     * @param context Context of database helper usage.
     */
    public ForecastDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_SERIES);
        db.execSQL(SQL_CREATE_RATES);
        db.execSQL(SQL_CREATE_ANNS);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(SQL_DELETE_ANNS);
        db.execSQL(SQL_DELETE_RATES);
        db.execSQL(SQL_DELETE_SERIES);
        onCreate(db);
    }

    /**
     * Series table columns description class.
     *
     * @author Todor Balabanov
     */
    public static abstract class SeriesColumns {
        public static final String TABLE_NAME = "series";
        public static final String COLUMN_NAME_SYMBOL = "symbol";
        public static final String COLUMN_NAME_PERIOD = "period";
    }

    /**
     * Rates table columns description class.
     *
     * @author Todor Balabanov
     */
    public static abstract class RatesColumns implements BaseColumns {
        public static final String TABLE_NAME = "rates";
        public static final String COLUMN_NAME_SYMBOL = "symbol";
        public static final String COLUMN_NAME_PERIOD = "period";
        public static final String COLUMN_NAME_TIME = "time";
        public static final String COLUMN_NAME_OPEN = "open";
        public static final String COLUMN_NAME_LOW = "low";
        public static final String COLUMN_NAME_HIGH = "high";
        public static final String COLUMN_NAME_CLOSE = "close";
        public static final String COLUMN_NAME_VOLUME = "volume";
    }

    /**
     * ANN table columns description class.
     *
     * @author Todor Balabanov
     */
    public static abstract class ANNsColumns implements BaseColumns {
        public static final String TABLE_NAME = "anns";
        public static final String COLUMN_NAME_SYMBOL = "symbol";
        public static final String COLUMN_NAME_PERIOD = "period";
        public static final String COLUMN_NAME_NEURONS = "neurons";
        public static final String COLUMN_NAME_ACTIVITIES = "activities";
        public static final String COLUMN_NAME_WEIGHTS = "weights";
    }
}
