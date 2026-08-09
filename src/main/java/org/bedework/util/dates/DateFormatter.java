package org.bedework.util.dates;

import org.bedework.base.exc.BedeworkBadDateException;
import org.bedework.util.timezones.Timezones;

import net.fortuna.ical4j.util.TimeZones;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class DateFormatter {
  public static final DateFormatter icalDateFormat =
      new DateFormatter("yyyyMMdd");

  public static final DateFormatter icalDateTimeFormat =
      new DateFormatter("yyyyMMdd'T'HHmmss");

  public static final DateFormatter icalDateTimeUTCFormat =
      getUTCDateFormatter("yyyyMMdd'T'HHmmss'Z'");

  public static final DateFormatter webDateFormat =
      new DateFormatter("yyyy'-'MM'-'dd");

  public static final DateFormatter webDateTimeFormat =
      new DateFormatter("yyyy'-'MM'-'dd'T'HH':'mm':'ss");

  public static final DateFormatter webDateTimeUTCFormat =
      getUTCDateFormatter("yyyy'-'MM'-'dd'T'HH':'mm':'ss'Z'");

  public static final DateFormatter httpFormat =
      getUTCDateFormatter("EEE, d MMM yyyy HH:mm:ss 'GMT'");

  private final DateFormat df;
  private final boolean noTz;

  public DateFormatter(final DateFormat format) {
    df = format;
    noTz = false;
  }

  public DateFormatter(final String format) {
    df = new SimpleDateFormat(format);
    noTz = false;
  }

  public static DateFormatter getUTCDateFormatter(final String format) {
    final var formatter = new DateFormatter(format, true);
    formatter.df.setTimeZone(TimeZone.getTimeZone(
        TimeZones.UTC_ID));
    formatter.df.setLenient(false);

    return formatter;
  }

  private DateFormatter(final String format,
                        final boolean noTz) {
    df = new SimpleDateFormat(format);
    this.noTz = noTz;
  }

  public DateFormatter(final int style) {
    df = DateFormat.getDateInstance(style);
    noTz = false;
  }

  /**
   * @param val date
   * @return String formatted date
   */
  public synchronized String fromDate(final Date val) {
    if (!noTz) {
      df.setTimeZone(Timezones.getDefaultTz());
    }
    return df.format(val);
  }

  /**
   * @param val date
   * @param zone specific timezone
   * @return String formatted date
   */
  public synchronized String fromDate(final Date val,
                                      final TimeZone zone) {
    df.setTimeZone(zone);
    return df.format(val);
  }

  /**
   * @return String formatted current date
   */
  public synchronized String fromDate() {
    return fromDate(new Date());
  }

  public synchronized Date toDate(final String val) {
    if (!noTz) {
      df.setTimeZone(Timezones.getDefaultTz());
    }
    try {
      return df.parse(val);
    } catch (final Throwable t) {
      throw new BedeworkBadDateException(val);
    }
  }

  public synchronized Date toDate(final String val,
                                  final TimeZone zone) {
    df.setTimeZone(zone);
    try {
      return df.parse(val);
    } catch (final Throwable t) {
      throw new BedeworkBadDateException(val);
    }
  }

  /** Check value is of correct format.
   *
   * @param val String to check
   * @return boolean
   */
  public boolean matches(final String val) {
    try {
      toDate(val);
      return true;
    } catch (final Throwable t) {
      return false;
    }
  }

  public static Date parseDate(final String dt) {
    try {
      if (dt.contains("T")) {
        if (!dt.contains("-")) {
          return icalDateTimeUTCFormat.toDate(dt);
        }

        return webDateTimeUTCFormat.toDate(dt);
      }

      if (!dt.contains("-")) {
        return icalDateFormat.toDate(dt);
      }

      return webDateFormat.toDate(dt);
    } catch (final Throwable t) {
      throw new BedeworkBadDateException();
    }
  }

  /** Get RFC822 form, e.g. "Wed, 21 Oct 2015 07:28:00 GMT"
   * from "yyyyMMddThhmmssZ"
   *
   * @param val String "yyyyMMddThhmmssZ"
   * @return Date
   */
  public static String fromICalDateTimeUTCtoHttp(final String val) {
    try {
        return httpFormat.fromDate(
            icalDateTimeUTCFormat.toDate(val));
    } catch (final Throwable t) {
      throw new BedeworkBadDateException(val);
    }
  }
}
