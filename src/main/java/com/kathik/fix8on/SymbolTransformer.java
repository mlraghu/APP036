package com.kathik.fix8on;

import java.util.function.Function;
import quickfix.FieldNotFound;
import quickfix.Message;
import quickfix.field.Symbol;

/**
 * A class to house symbol transformers
 *
 * @author boxcat
 *
 */
public abstract class SymbolTransformer implements Function<Message, Message> {

    private static final class MSGSymbolTransformer extends SymbolTransformer {

        /**
         * Simple transformation of the symbol - just reverses the symbol.
         */
        @Override
        public Message apply(Message t) {
            try {
                String orig = t.getHeader().getString(Symbol.FIELD);
                StringBuilder sb = new StringBuilder(orig);
                t.getHeader().setString(Symbol.FIELD, sb.reverse().toString());
            } catch (FieldNotFound e) {
                // Field not found, so no transformation is possible.
                // The original message is returned unmodified.
            }
            return t;
        }
    }

    public static SymbolTransformer of(String from) {
        return switch (from) {
            case "MSG" -> new MSGSymbolTransformer();
            default -> null;
        };
    }
}