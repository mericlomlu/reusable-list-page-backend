package com.mericlomlu.listpage.shared;

import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;
import org.springframework.stereotype.Component;

@Component
class WireValueConverterFactory implements ConverterFactory<String, WireValue> {

  @Override
  public <T extends WireValue> Converter<String, T> getConverter(Class<T> targetType) {
    return value -> WireValue.parse(targetType, value);
  }
}
