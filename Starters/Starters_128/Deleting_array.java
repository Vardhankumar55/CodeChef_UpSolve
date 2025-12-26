import java.util.*;
class Deleting_array{
public static void main(String [] args){
Scanner s=new Scanner(System.in);
int t=s.nextInt();

while(t>0){
int n=s.nextInt();
int [] a=new int[n];
int [] c=new int[n];
for(int i=0;i<n;i++){
a[i]=s.nextInt();
}

for(int i=0;i<n;i++){
c[i]=s.nextInt();
}

int minn=Integer.MAX_VALUE,sum=0;
for(int i=0;i<n;i++){
minn=Math.min(minn,c[i]);
sum+=minn*a[i];
}
System.out.println(sum);
t--;
}

}
}