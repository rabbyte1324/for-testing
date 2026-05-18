package com.training.intern.minijobmatch.infrastructure.repository.database.dsl;

import org.jooq.Field;

import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.val;

public abstract class EncryptedDatabaseDslBaseRepository {

  private static final String DECRYPTED_SQL =
      "CONVERT(AES_DECRYPT(UNHEX({0}), SHA2({1}, 512)) USING utf8)";
  private static final String PREFIX_DECRYPTED = "decrypted_";

  public static Field<String> decryptedField(Field<String> encryptedField, String encryptionKey) {
    return field(DECRYPTED_SQL, String.class, encryptedField, val(encryptionKey))
        .as(decryptedFieldAlias(encryptedField));
  }

  public static String decryptedFieldAlias(Field<String> encryptedField) {
    return PREFIX_DECRYPTED + encryptedField.getName();
  }
}
