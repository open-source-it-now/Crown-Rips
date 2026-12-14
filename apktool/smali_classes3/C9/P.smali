.class LC9/P;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LC9/Q;


# direct methods
.method public constructor <init>(LC9/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC9/P;->a:LC9/Q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/P;->a:LC9/Q;

    .line 2
    .line 3
    check-cast p1, LD9/g;

    .line 4
    .line 5
    invoke-static {p0, p1}, LC9/Q;->e(LC9/Q;LD9/g;)LC9/d0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
