.class Lo9/e;
.super Ljava/lang/Object;

# interfaces
.implements LD9/e$a;


# instance fields
.field private final a:Z

.field private final b:LL8/a;

.field private final c:LL8/a;


# direct methods
.method public constructor <init>(ZLL8/a;LL8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lo9/e;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lo9/e;->b:LL8/a;

    .line 7
    .line 8
    iput-object p3, p0, Lo9/e;->c:LL8/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(LC9/v0;LC9/v0;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo9/e;->a:Z

    .line 2
    .line 3
    iget-object v1, p0, Lo9/e;->b:LL8/a;

    .line 4
    .line 5
    iget-object p0, p0, Lo9/e;->c:LL8/a;

    .line 6
    .line 7
    invoke-static {v0, v1, p0, p1, p2}, Lo9/g;->c(ZLL8/a;LL8/a;LC9/v0;LC9/v0;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
