package xyz.pixelatedw.mineminenomi.api.util;

public interface INumberRange<N extends Number> {
  boolean isInfinite();
  
  boolean isFixed();
  
  boolean isRange();
  
  N getMin();
  
  N getMax();
}


/*
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.2.33
 */