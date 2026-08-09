package org.bedework.util.dates.test;

import org.junit.jupiter.api.Test;

import static org.bedework.util.dates.DateFormatter.httpFormat;
import static org.bedework.util.dates.DateFormatter.icalDateFormat;
import static org.bedework.util.dates.DateFormatter.icalDateTimeFormat;
import static org.bedework.util.dates.DateFormatter.icalDateTimeUTCFormat;
import static org.bedework.util.dates.DateFormatter.webDateFormat;
import static org.bedework.util.dates.DateFormatter.webDateTimeFormat;
import static org.bedework.util.dates.DateFormatter.webDateTimeUTCFormat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DateFormatterTest {

  /**
   *
   */
  @Test
  public void testBasics() {
    assertTrue(icalDateTimeFormat.matches("20260804T221000"),
               "icalDateTimeFormat should match 20260804T221000");
    assertTrue(icalDateTimeUTCFormat.matches("20260804T221000Z"),
               "icalDateTimeUTCFormat should match 20260804T221000Z");

    assertTrue(icalDateFormat.matches("20260804"),
               "icalDateFormat should match 20260804");

    assertTrue(webDateFormat.matches("2026-08-04"),
               "webDateFormat should match 2026-08-04");
    assertTrue(webDateTimeFormat.matches("2026-08-04T22:10:00"),
               "webDateTimeFormat should match 2026-08-04T22:10:00");
    assertTrue(webDateTimeUTCFormat.matches("2026-08-04T22:10:00Z"),
               "webDateTimeUTCFormat should match 2026-08-04T22:10:00Z");

    assertTrue(httpFormat.matches("Wed, 21 Oct 2015 07:28:00 GMT"),
               "httpFormat should match Wed, 21 Oct 2015 07:28:00 GMT");

    assertFalse(icalDateTimeFormat.matches("20260804xxT221000"),
               "icalDateTimeFormat should NOT match 20260804xxT221000");
    assertFalse(icalDateTimeUTCFormat.matches("20260804xxT221000Z"),
               "icalDateTimeUTCFormat should NOT match 20260804xxT221000Z");

    assertFalse(icalDateFormat.matches("20260804xx"),
               "icalDateFormat should NOT match 20260804xx");

    assertFalse(webDateFormat.matches("2026-08-04xx"),
               "webDateFormat should NOT match 2026-08-04xx");
    assertFalse(webDateTimeFormat.matches("2026-08-04xxT22:10:00"),
               "webDateTimeFormat should NOT match 2026-08-04xxT22:10:00");
    assertFalse(webDateTimeUTCFormat.matches("2026-08-04xxT22:10:00Z"),
               "webDateTimeUTCFormat should NOT match 2026-08-04xxT22:10:00Z");

    assertFalse(httpFormat.matches("Wedxx, 21 Oct 2015 07:28:00 GMT"),
               "httpFormat should NOT match Wedxx, 21 Oct 2015 07:28:00 GMT");
  }
}
