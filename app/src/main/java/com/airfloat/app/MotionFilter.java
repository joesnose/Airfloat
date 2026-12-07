package com.airfloat.app;

/** Adaptive quaternion low-pass filter; never changes the world anchor. */
final class MotionFilter {
 private double[] filtered, previous;
 private long last;
 private double speed;
 void reset(){filtered=null;previous=null;last=0;speed=0;}
 private static double dot(double[] a,double[] b){double d=0;for(int i=0;i<4;i++)d+=a[i]*b[i];return d;}
 double[] apply(double[] q,long now,double strength){
  if(filtered==null||now<=last||now-last>250000000L||strength<=0){
   filtered=q.clone();previous=q.clone();last=now;speed=0;return filtered.clone();
  }
  double dt=(now-last)*1e-9;last=now;
  double angle=2*Math.acos(Math.min(1,Math.abs(dot(previous,q))));
  previous=q.clone();
  speed+=(1-Math.exp(-dt/.035))*(angle/dt-speed);
  double tau=(.012+.105*strength)/(1+speed*5);
  double alpha=1-Math.exp(-dt/tau);
  double sign=dot(filtered,q)<0?-1:1;
  for(int i=0;i<4;i++)filtered[i]+=(sign*q[i]-filtered[i])*alpha;
  Pose.unit(filtered);
  return filtered.clone();
 }
}
