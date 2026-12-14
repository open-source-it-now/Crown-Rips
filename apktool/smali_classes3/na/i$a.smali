.class Lna/i$a;
.super Ljava/lang/Object;

# interfaces
.implements Lla/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lna/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# instance fields
.field private final a:I

.field private final b:Ljava/lang/String;

.field private final c:Lla/d;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lla/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lna/i$a;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lna/i$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lna/i$a;->c:Lla/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lna/i$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
