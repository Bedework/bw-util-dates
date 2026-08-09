package org.bedework.util.dates;

import java.text.DateFormat;
import java.util.Locale;

public class LocalizedDatesUtil {
  public Locale currentLocale;

  private DateFormatter longDateFormat;

  private DateFormatter shortDateFormat;

  private DateFormatter longTimeFormat;

  private DateFormatter shortTimeFormat;

  /**
   * Obtain an instance
   */
  public LocalizedDatesUtil() {
  }

  public synchronized LocalizedDatesUtil setLocale(final Locale l) {
    cmpLocales:
    {
      if (l == null) {
        if (currentLocale != null) {
          break cmpLocales;
        }

        return this; // same
      }

      if (currentLocale == null) {
        break cmpLocales;
      }

      if (!l.equals(currentLocale)) {
        break cmpLocales;
      }

      return this; // same
    }

    // Local changed
    currentLocale = l;

    longDateFormat = null;
    shortDateFormat = null;
    longTimeFormat = null;
    shortTimeFormat = null;

    return this;
  }

  public synchronized DateFormatter getLongDateFormat() {
    if (longDateFormat == null) {
      if (currentLocale == null) {
        longDateFormat = new DateFormatter(
            DateFormat.getDateInstance(DateFormat.LONG));
      } else {
        longDateFormat = new DateFormatter(
            DateFormat.getDateInstance(DateFormat.LONG,
                                       currentLocale));

      }
    }

    return longDateFormat;
  }

  public synchronized DateFormatter getShortDateFormat() {
    if (shortDateFormat == null) {
      if (currentLocale == null) {
        shortDateFormat = new DateFormatter(
            DateFormat.getDateInstance(DateFormat.SHORT));
      } else {
        shortDateFormat = new DateFormatter(
            DateFormat.getDateInstance(DateFormat.SHORT,
                                       currentLocale));

      }
    }

    return shortDateFormat;
  }

  public synchronized DateFormatter getLongTimeFormat() {
    if (longTimeFormat == null) {
      if (currentLocale == null) {
        longTimeFormat = new DateFormatter(
            DateFormat.getTimeInstance(DateFormat.LONG));
      } else {
        longTimeFormat = new DateFormatter(
            DateFormat.getTimeInstance(DateFormat.LONG,
                                       currentLocale));

      }
    }

    return longTimeFormat;
  }

  public synchronized DateFormatter getShortTimeFormat() {
    if (shortTimeFormat == null) {
      if (currentLocale == null) {
        shortTimeFormat = new DateFormatter(
            DateFormat.getTimeInstance(DateFormat.SHORT));
      } else {
        shortTimeFormat = new DateFormatter(
            DateFormat.getTimeInstance(DateFormat.SHORT,
                                       currentLocale));

      }
    }

    return shortTimeFormat;
  }

}
