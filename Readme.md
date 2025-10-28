# 第一章 增加钱包功能的需求说明

## 一、项目背景

“饿了吧”项目中，用户原本只能通过银行卡或第三方（如支付宝、微信支付等）完成支付，但缺乏电子钱包功能，导致无法支持充值返点、退款暂存、透支（贷款）、收款等功能。而电子钱包在现代电商平台中已成为必要的资金管理工具，能够提升平台的用户黏性，方便资金管理，提高用户体验。

## 二、需求分析

### 1. 项目目标

在现有“饿了吧”项目基础上，新增虚拟钱包功能。该钱包应具备充值、提现、支付、查询等基础功能，并支持资金冻结、透支等高级功能，旨在提供更加完善的支付服务、提高资金留存率，并增强用户体验。

### 2. 涉众

用户：普通用户，作为钱包的主要使用者，享受充值、提现、支付、余额查询等服务。

商家：接受用户支付，订单资金暂时冻结，待确认后解冻。

第三方支付机构：提供充值、提现的资金渠道。

### 3. 待解决问题

提供充值奖励机制，鼓励用户充值并在平台留存资金。

提供提现扣费规则，防止平台因奖励机制被恶意利用。

实现钱包间的资金支付，并保障交易原子性。

提供用户的余额查询、交易流水查询功能，便于用户管理。

支持资金冻结及解冻机制，确保交易安全。

支持透支功能，并提供透支利息的计算规则。

## 三、业务分析

### 1. 业务概念

钱包：用于管理用户在平台中的资金账户，支持充值、提现、支付、查询等功能。

奖励机制：充值时按一定比例给予用户奖励，提现时根据一定规则扣除奖励或手续费。

支付：从用户钱包到商家钱包之间进行的资金转移。

冻结：在买家付款后，资金暂时冻结，待买家确认收货后解冻。

透支：允许用户一定额度的透支，超期未还款收取利息。

### 2. 业务流程分析

充值流程：用户发起充值，系统根据充值金额及奖励规则充值并记录流水。

提现流程：用户发起提现，系统根据提现规则扣除奖励或手续费。

支付流程：用户在钱包中发起支付请求，系统完成支付并生成交易流水。

冻结流程：用户支付成功后，资金进入卖家钱包的冻结状态，待买家确认收货后解冻。

透支流程：用户发起支付请求，如账户余额不足则触发透支，并开始计息。

## 四、需求细化

### 1. 执行者分析

普通用户：可执行充值、提现、查询余额、支付、透支功能。

平台系统：负责执行奖励规则、扣除提现手续费，支持透支利息管理及冻结功能的解冻。

商家：接收支付资金，需等待系统解冻流程。

### 2. 用例分析

用户充值：用户进入充值界面，选择充值金额，系统根据规则进行奖励，完成后记录交易流水。

用户提现：用户申请提现，系统扣除手续费并记录流水。

钱包支付：用户选择钱包支付，系统从用户钱包向商家钱包转账，并记录交易流水。

查询功能：用户或系统查询交易流水，显示指定期间内的充值、提现、支付记录。

资金冻结与解冻：用户支付后，资金冻结，买家确认收货后解冻。

透支功能：用户支付时透支额度不足，系统自动生成透支并开始计息。

### 3. 非功能性需求分析

安全性：保证支付交易的原子性，避免出现资金缺失。

性能：响应速度快，能支持高并发操作。

可扩展性：奖励规则、透支利息等功能应具备灵活配置的能力，方便未来扩展。

# 第二章 增加钱包功能的设计文档

## 一、数据库设计

### 1. 数据库概念模型：ER图展示各实体之间的关系

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c61a357e-329c-4526-b534-6f3525b85422/1f9d1e28f1734ffc9af2258c63b8790e3d1f3fba954ef7e71428c1bb14d2a00b.jpg)

### 2.数据表设计：列出每个数据表的结构，包括字段、类型、约束等信息。

商家虚拟钱包表：bvirtualwallet  

<table><tr><td>No</td><td>字段名</td><td>数据类型</td><td>约束</td><td>说明</td></tr><tr><td>1</td><td>walletId</td><td>int</td><td>NN,PK</td><td>虚拟钱包账号</td></tr><tr><td>2</td><td>businessId</td><td>int(11)</td><td>NN,FK</td><td>商家编号</td></tr><tr><td>3</td><td>balance</td><td>decimal(5,2)</td><td>NN</td><td>钱包余额</td></tr></table>

用户虚拟钱包表：virtualwallet  

<table><tr><td>No</td><td>字段名</td><td>数据类型</td><td>约束</td><td>说明</td></tr><tr><td>1</td><td>walletId</td><td>int</td><td>NN,PK</td><td>虚拟钱包账号</td></tr><tr><td>2</td><td>userId</td><td>varchar(20)</td><td>NN,FK</td><td>用户编号</td></tr><tr><td>3</td><td>balance</td><td>decimal(5,2)</td><td>NN</td><td>钱包余额</td></tr></table>

交易流水表 virtualwallettransaction  

<table><tr><td>No</td><td>字段名</td><td>数据类型</td><td>约束</td><td>说明</td></tr><tr><td>1</td><td>transactionId</td><td>int</td><td>PK,NN</td><td>交易流水编号</td></tr><tr><td>2</td><td>createTime</td><td>varchar(20)</td><td>NN</td><td>交易时间</td></tr><tr><td>3</td><td>amount</td><td>decimal(5,2)</td><td>NN</td><td>交易金额</td></tr><tr><td>4</td><td>status</td><td>varchar(20)</td><td>NN</td><td>交易类型</td></tr><tr><td>5</td><td>fromWalletId</td><td>int</td><td></td><td>出账钱包账号</td></tr><tr><td>6</td><td>toWalletId</td><td>int</td><td></td><td>入账钱包账号</td></tr><tr><td>7</td><td>walletId</td><td>int</td><td>FK,NN</td><td>钱包账号</td></tr></table>

## 二、接口设计

### 1. BVirtualWallet/BusinessId

参数：Businessld

返回值：CommonResult<BVirtualWallet>

功能：根据商家编号查询商家虚拟钱包信息

### 2. VirtualWallet/UserId

参数：UserID

返回值：CommonResult<VirtualWallet>

功能：根据用户编号查询虚拟钱包

### 3. VirtualWallet/WalletId

参数：WalletId

返回值：CommonResult<BigDecimal>

功能：根据钱包账号查询余额

### 4. VirtualWallet/FromWalletId

参数：WalletId，amount

返回值：CommonResult<Integer>

功能：从虚拟钱包账号为WalletId的钱包提现amount（金额数）

### 5.VirtualWallet/ToWalletId

参数：WalletId，amount

返回值：CommonResult<Integer>

功能：给虚拟钱包账号为WalletId的钱包充值amount（金额数）

### 6.VirtualWallet/WalletId

参数：fromWalletId，toWalletId，amount，orderId

返回值：CommonResult<Integer>

功能：支付订单，从出账钱包账号转账给入账钱包账号，支付金额为amount,

### 7.VirtualWalletTransaction/WalletId

参数：WalletId

返回值：CommonResult<List>

功能：根据虚拟钱包账号列出交易流水

## 三、代码实现

虚拟钱包使用基于DDD的充血模型实现。Mapper层负责数据访问，Service层负责业务逻辑，Controller层负责暴露接口。钱包中的充血模型只需要考虑在Service层实现即可，Controller层和Mapper层可仍然使用贫血模型设计。

### Service层

```java
public class VirtualWallet{//Domain领域模型（充血模型） 
    private Integer walletId; 
    private BigDecimal balance = BigDecimal.ZERO; 
    private String userId; 
    public String getUserId() { 
        return userId; 
    } 
    public void setUserId(StringUserId) { 
        this.userId  = userId; 
    } 
    public Integer getWalletId() {
        return walletId; 
    } 
    public void setWalletId(
        this.walletId= walletId;  
    } 
    public BigDecimal getBalance(){ 
        return balance; 
    } 
    public void setBalance(BigDecimal balance){ 
        this.balance = balance;
    }
    public VirtualWallet(Integer preAllocatedId) {
        this.walletId = preAllocatedId;//预分配的Id}  
    }
    //提现（出账）
    public void debit(BigDecimal amount) throws InsufficientBalanceException{
        if (this.balance compareTo(amount) < 0）{
            throw new InsufficientBalanceException("余额不足");
        }
        this.balance=balance.Subtract(amount);
    }
    //充值（入账）
    public void credit(BigDecimal amount) throws InvalidAmountException{
        if(amount compareTo(BigDecimal.ZERO) < 0  ）{
            throw new InvalidAmountException("输入的金额无效");
        }
        this.balance = this.balance.add(amount);  
    } 
    public BigDecimal balance(){
        return this.balance;//获取余额
    }
}
```

```java
public class VirtualWalletServiceImpl implements VirtualWalletService {
    @Autowired
    private VirtualWalletMapper virtualWalletMapper;
    @Autowired
    private VirtualWalletTransactionMapper transactionMapper;
    @Autowired
    private BVirtualWalletMapper bvirtualWalletMapper;
    @Autowired
    private OrdersMapper ordersMapper;
    @Override
    public VirtualWallet getVirtualWalletByUserId(String userId) {
        return virtualWalletMapper.getVirtualWalletByUserId(userId);
    }
    @Override
    public VirtualWallet getVirtualWallet(Integer walletId) {
        return virtualWalletMapper.getVirtualWallet(walletId);
    }
    @Override
    public BigDecimal getBalance(Integer walletId) {
        return virtualWalletMapper.getBalance(walletId);
    }
    //提现
    @Override
    public int debit(Integer walletId, BigDecimal amount) {
        VirtualWallet wallet = virtualWalletMapper.getVirtualWallet(walletId);
        VirtualWalletTransaction transaction = new VirtualWalletTransaction();
        try {
            wallet.debit(amount);
        } catch(InsufficientBalanceException e){
            transaction.setStatus(TransactionStatus.DEBIT_FAILED);
            e.printStackTrace();
            return 0;
        }
        virtualWalletMapper.updateBalance(walletId, wallet.balance());
        transaction.setAmount(amount);
        transaction.setWalletId(walletId);
        transaction.setFromWalletId(walletId);
        transaction.setToWalletId(null);
        transaction.setStatus(TransactionStatus.DEBIT_SUCCESS);
        transaction.setCreateTime(CommonUtil.getCurrentDate());
        int result=transactionMapper.saveTransaction(transaction);
        return result;
    }
    //充值
    @Override
    public int credit(Integer walletId, BigDecimal amount) {
        VirtualWallet wallet = virtualWalletMapper.getVirtualWallet(walletId);
        BigDecimal balance=virtualWalletMapper.getBalance(walletId);
        VirtualWalletTransaction transaction = new VirtualWalletTransaction();
        try {
            wallet.credit(amount);
        } catch (InvalidAmountException e) {
            transaction.setStatus(TransactionStatus.CREDIT_FAILED);
            e.printStackTrace();
            return 0;
        }
        virtualWalletMapper.updateBalance(walletId,balance);
        transaction.setAmount(amount);
        transaction.setWalletId(walletId);
        transaction.setFromWalletId(null);
        transaction.setToWalletId(walletId);
        transaction.setCreateTime(CommonUtil.getCurrentDate());
        transaction.setStatus(TransactionStatus.CREDIT_SUCCESS);
        int result=transactionMapper.saveTransaction(transaction);
        return result;
    }
    //支付
    @Override
    public int transfer(Integer fromWalletId, Integer toWalletId, BigDecimal amount, Integer orderId) {
        VirtualWallet fromwallet = virtualWalletMapper.getVirtualWallet(fromWalletId);
        BVirtualWallet towallet = bvirtualWalletMapper.getVirtualWallet(toWalletId);
        VirtualWalletTransaction transaction = new VirtualWalletTransaction();
        int result=0;
        transaction.setStatus(TransactionStatus.TO_BE_PAY);
        try {
            fromwallet.debit(amount);
        } catch (InsufficientBalanceException e) {
            transaction.updateStatus(transaction.getTransactionId(), TransactionStatus.FAILED);
            e.printStackTrace();
            return 0;
        }
        try {
            towallet.credit(amount);
        } catch (InvalidAmountException e) {
            transaction.updateStatus(transaction.getTransactionId(), TransactionStatus.FAILED);
            e.printStackTrace();
            return 0;
        }
        virtualWalletMapper.updateBalance(fromWalletId, fromwallet.balance());
        bvirtualWalletMapper.updateBalance(toWalletId, towallet.balance());
        transaction.setAmount(amount);
        transaction.setWalletId(fromWalletId);
        transaction.setFromWalletId(fromWalletId);
        transaction.setToWalletId(toWalletId);
        transaction.setCreateTime(CommonUtil.getCurrentDate());
        transaction.updateStatus(transaction.getTransactionId(), TransactionStatus.PAID);
        result=transactionMapper.saveTransaction(transaction);
        //修改订单状态
        result=ordersMapper.turnOrderState(orderId);
        return result;
    }
}
```

# 第三章 增加钱包功能的测试文档

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c61a357e-329c-4526-b534-6f3525b85422/e9113edcbd13901393e74664bba08e32e8368dda82f924b6a937ea71bbf151b8.jpg)

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c61a357e-329c-4526-b534-6f3525b85422/5b515e37fc5e53f14138faebfa9dec39dd11d977332dbada9af07632dfa2a3f5.jpg)

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c61a357e-329c-4526-b534-6f3525b85422/9ad03fa8a5548dc89185af3b89fc6df65a57f6b6ef13e6a898ea874d9b1cf144.jpg)

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c61a357e-329c-4526-b534-6f3525b85422/18d57dccb979dde6232efa95b858cd204f20054f417987e03f68d43deae9aa2d.jpg)

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c61a357e-329c-4526-b534-6f3525b85422/70064c810ea04b9414268c109a4f268e55f3c6621078f0a4426e43f2dd15da29.jpg)

# 

# 第四章 积分系统的需求说明

## 一、项目背景

在电商行业中，积分系统是提升用户粘性的重要手段。通过积分奖励和兑换机制，可以有效激励用户完成更多交易，提高平台的用户留存率和活跃度。本次实验的目标是为饿了吧项目设计并实现一个积分系统。

## 二、需求分析

### 1. 项目目标

设计一个功能全面的积分系统，包括积分赚取、兑换和查询功能。确保系统的性能和数据一致性，支持高并发场景下的稳定运行。提供接口以便与其他业务系统（如订单系统、营销系统）无缝集成。

### 2. 涉众

用户：使用积分系统赚取和消费积分。

平台管理员：管理积分规则和监控系统运行。

### 3. 待解决问题

如何设计积分的赚取和兑换规则。

如何确保积分系统的数据一致性和高性能。

如何实现与其他系统的接口集成。

## 三、业务分析

### 1. 业务概念

积分系统是用户通过特定行为（如下单、签到、评论等）赚取积分，并将积分用于兑换优惠或商品的服务平台。系统还需支持积分余额查询和明细查看。

### 2. 业务流程分析

积分赚取流程：

- 用户完成行为（如下单）。

- 相关业务系统通知积分系统。

- 积分系统根据规则增加用户积分，并记录明细。

积分兑换流程：

- 用户在前端选择兑换。

- 兑换请求通过换购商城发送到积分系统。

- 积分系统扣减积分，完成兑换。

积分查询流程：

- 用户通过前端发起查询请求。

- 积分系统返回积分余额和明细。

## 四、需求细化

### 1. 执行者分析

用户：

- 赚取积分。

- 查询积分余额及明细。

- 消费积分兑换商品或优惠。

管理员：

- 配置积分规则（如兑换比例、有效期等）。

- 查询和监控积分使用情况。

### 2. 用例分析

用例 1: 积分赚取

- 行为：用户完成下单操作。

- 系统：订单系统通知积分系统增加积分。

- 响应：积分系统更新用户积分，并记录积分明细。

用例2：积分兑换

- 行为：用户在商城中使用积分兑换商品。

- 系统：换购商城调用积分系统扣除积分。

- 响应：积分系统更新用户积分，并记录扣除明细。

用例 3: 积分查询

- 行为：用户查询积分余额。

- 系统：前端调用积分系统查询接口。

- 响应：系统返回当前积分余额及详细明细。

### 3. 非功能性需求分析

数据一致性：确保积分增加和扣减操作的事务一致性。

# 第五章 积分系统的设计文档

## 一、接口设计

### CreditController

#### GET getTotalCreditByUserId

GET /Credit/totalNum

功能：获得当前用户的全部可用积分数目

**请求参数**

| 名称          | 位置    | 类型      | 必选  | 说明          |
| ----------- | ----- | ------- | --- | ----------- |
| creditld    | query | integer | 否   | none        |
| deleted     | query | integer | 否   | 0:未删除 1:已删除 |
| userld      | query | string  | 否   | none        |
| channelType | query | integer | 否   | none        |
| num         | query | integer | 否   | none        |
| createTime  | query | string  | 否   | none        |
| expiredTime | query | string  | 否   | none        |

**返回示例**

```json
{
    "code": 0,
    "message": "", 
    "result": 0
}
```

**返回结果**

| 状态码 | 状态码含义 | 说明   | 数据模型                |
| --- | ----- | ---- | ------------------- |
| 200 | OK    | none | CommonResultInteger |

#### GET getAvailableCreditByUserId

GET /Credit/availableCredit

功能：获得当前用户的全部可用积分明细

**请求参数**

| 名称          | 位置    | 类型      | 必选  | 说明          |
| ----------- | ----- | ------- | --- | ----------- |
| creditld    | query | integer | 否   | none        |
| deleted     | query | integer | 否   | 0:未删除 1:已删除 |
| userld      | query | string  | 否   | none        |
| channelType | query | integer | 否   | none        |
| num         | query | integer | 否   | none        |
| createTime  | query | string  | 否   | none        |
| expiredTime | query | string  | 否   | none        |

**返回示例**

```json
{
    "code": 0,
    "message": "", 
    "result": [ 
        "resultCode": 0,
        "deleted": 0,
        "UserID": "", 
        "channelType": 0,
        "num": 0,
        "createTime": "", 
        "expiredTime": ""
    }
}
```

}

返回结果

| 状态码 | 状态码含义 | 说明   | 数据模型                   |
| --- | ----- | ---- | ---------------------- |
| 200 | OK    | none | CommonResultListCredit |

#### GET getCreditByUserId

GET /Credit/userId

功能：获得当前用户的全部积分流水明细

**请求参数**

| 名称          | 位置    | 类型      | 必选  | 说明          |
| ----------- | ----- | ------- | --- | ----------- |
| creditld    | query | integer | 否   | none        |
| deleted     | query | integer | 否   | 0:未删除 1:已删除 |
| userld      | query | string  | 否   | none        |
| channelType | query | integer | 否   | none        |
| num         | query | integer | 否   | none        |
| createTime  | query | string  | 否   | none        |
| expiredTime | query | string  | 否   | none        |

**返回示例**

```javascript
{ 
    "code":0, 
    "message": "", 
    "result": [ 
        { 
            "creditId":0, 
            "deleted":0, 
            "UserID": "", 
            "channelType":0, 
            "num":0,
            "createTime": "", 
            "expiredTime": "" 
        } 
    ]
}
```

**返回结果**

| 状态码 | 状态码含义 | 说明   | 数据模型                   |
| --- | ----- | ---- | ---------------------- |
| 200 | OK    | none | CommonResultListCredit |

#### POST insertCredit

POST /Credit/userId

功能：向积分流水表中添加一条记录（注意要判断，不能使消费积分大于当前积分）

**请求参数**

| 名称          | 位置    | 类型      | 必选  | 说明          |
| ----------- | ----- | ------- | --- | ----------- |
| creditld    | query | integer | 否   | none        |
| deleted     | query | integer | 否   | 0:未删除 1:已删除 |
| userld      | query | string  | 否   | none        |
| channelType | query | integer | 否   | none        |
| num         | query | integer | 否   | none        |
| createTime  | query | string  | 否   | none        |
| expiredTime | query | string  | 否   | none        |

**返回示例**

```json
{
    "code": 0,
    "message": "", 
    "result": 0
}
```

**返回结果**

| 状态码 | 状态码含义 | 说明   | 数据模型                |
| --- | ----- | ---- | ------------------- |
| 200 | OK    | none | CommonResultInteger |

#### GET getCreditByUserIdAndChannelType

GET /Credit/channelType

功能：获得当前用户指定类型的全部积分流水明细

**请求参数**

| 名称          | 位置    | 类型      | 必选  | 说明          |
| ----------- | ----- | ------- | --- | ----------- |
| creditld    | query | integer | 否   | none        |
| deleted     | query | integer | 否   | 0:未删除 1:已删除 |
| userld      | query | string  | 否   | none        |
| channelType | query | integer | 否   | none        |
| num         | query | integer | 否   | none        |
| createTime  | query | string  | 否   | none        |
| expiredTime | query | string  | 否   | none        |

**返回示例**

```javascript
{
    "code": 0,
    "message": "",
    "result": [
        {
            "creditId": 0,
            "deleted": 0,
            "userId": "",
            "channelType": 0,
            "num": 0,
            "createTime": "",
            "expiredTime": ""
        }
    ]
}    
```

**返回结果**

| 状态码 | 状态码含义 | 说明   | 数据模型                   |
| --- | ----- | ---- | ---------------------- |
| 200 | OK    | none | CommonResultListCredit |

**数据模型**

Credit

```json
{
    "creditId": 0,
    "deleted": 0,
    "userId": "string",
    "channelType": 0,
    "num": 0,
    "createTime": "string",
    "expiredTime": "string"
}
```

**属性**

| 名称          | 类型      | 必选    | 约束   | 中文名 | 说明          |
| ----------- | ------- | ----- | ---- | --- | ----------- |
| creditld    | integer | false | none |     | none        |
| deleted     | integer | false | none |     | 0:未删除 1:已删除 |
| userld      | string  | false | none |     | none        |
| channelType | integer | false | none |     | none        |
| num         | integer | false | none |     | none        |
| createTime  | string  | false | none |     | none        |
| expiredTime | string  | false | none |     | none        |

**CommonResultInteger**

```json
{ "code":0, "message": "string", "result":0 }
```

**属性**

| 名称      | 类型      | 必选    | 约束   | 中文名 | 说明   |
| ------- | ------- | ----- | ---- | --- | ---- |
| code    | integer | false | none |     | none |
| message | string  | false | none |     | none |
| result  | integer | false | none |     | none |

CommonResultListCredit

```json
{
    "code": 0,
    "message": "string",
    "result": [
        {
            "creditId": 0,
            "deleted": 0,
            "userId": "string",
            "channelType": 0,
            "num": 0,
            "createTime": "string",
            "expiredTime": "string"
        }
    ]
}
```

**属性**

| 名称      | 类型      | 必选    | 约束   | 中文名 | 说明   |
| ------- | ------- | ----- | ---- | --- | ---- |
| code    | integer | false | none |     | none |
| message | string  | false | none |     | none |

## 二、数据库设计

数据表设计：列出每个数据表的结构，包括字段、类型、约束等信息。

商家虚拟钱包表：credit

| 表名称         | 类型       | 说明                               |
| ----------- | -------- | -------------------------------- |
| creditld    | int      | 积分ID（主键，自增）                      |
| userld      | varchar  | 用户ID（外键）                         |
| channelType | int      | 存储积分变化的类型（0为下单返利，1为兑换消耗，2为活动赠送等） |
| num         | int      | 积分数目（正表示增加、负表示减少）                |
| createTime  | datetime | 积分增加或减少的时间                       |
| expiredTime | datetime | 积分过期的时间（积分减少时此项为空）               |

当前积分表（记录当前还未过期的积分）：credit_copy

| 名称          | 类型       | 说明                 |
| ----------- | -------- | ------------------ |
| creditld    | int      | 积分ID（主键，自增）        |
| userld      | varchar  | 用户ID（外键）           |
| channelType | int      | 存储积分变化的类型          |
| num         | int      | 积分数目（只有正值）         |
| createTime  | datetime | 积分增加或减少的时间         |
| expiredTime | datetime | 积分过期的时间            |
| deleted     | int      | 1表示该条记录已经删除，0表示为删除 |

## 三、代码实现

Controller层

```java
import com.neusoft.elmboot.po.CommonResult;
import com.neusoft.elmboot.po.Credit;
import com.neusoft.elmboot.service.CreditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
@RequestMapping("/Credit")
public class CreditController {
    @Autowired
    private CreditService creditService;
    @GetMapping("/totalNum")
    public CommonResult<Integer> getTotalCreditByUserId(Credit credit) throws Exception {
        return new CommonResult<Integer>(200, "success",
        creditService.getTotalCreditByUserId(credit.getUserId()));
    }
    @GetMapping("/availableCredit")
    public CommonResult<List<Credit>> getAvailableCreditByUserId(Credit credit) throws Exception {
        return new CommonResult<List<Credit>>(200, "success",
        creditService.getAvailableCreditByUserId(credit.getUserId()));
    }
    @GetMapping("/userId")
    public CommonResult<List<Credit>> getCreditByUserId(Credit credit) throws Exception {
        return new CommonResult<List<Credit>>(200, "success",
        creditService.getCreditByUserId(credit.getUserId()));
    }
    @GetMapping("/channelType")
    public CommonResult<List<Credit>> getCreditByUserIdAndChannelType(Credit credit) throws Exception {
        return new CommonResult<List<Credit>>(200, "success",
        creditService.getCreditByUserIdAndChannelType(credit.getUserId(),
        credit.getChannelType()));
    }
    @PostMapping("/userId")
    public CommonResult<Integer> insertCredit(Credit credit) throws Exception {
        return new CommonResult<Integer>(200, "success",
        creditService.insertCredit(credit));
    }
}
```

Service层

```java
import com.neusoft.elmboot.po.Credit;
import java.util.List;
public interface CreditService {
    //get total credit by userId
    public Integer getTotalCreditByUserId(String userId);
    public List<Credit> getAvailableCreditByUserId(String userId);
    //get credit by userId
    public List<Credit> getCreditByUserId(String userId);
    //get credit by userId and channelType
    public List<Credit> getCreditByUserIdAndChannelType(String userId, int channelType);
    public int insertCredit(Credit credit);
}
```

```java
import com.neusoft.elmboot.mapper.CreditMapper;
import com.neusoft.elmboot.po.Credit;
import com.neusoft.elmboot.po.CreditList;
import com.neusoft.elmboot.service.CreditService;
import com.neusoft.elmboot.util.CommonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class CreditServiceImpl implements CreditService     {
    @Autowired
    private CreditMapper creditMapper;
    @Override
    public Integer getTotalCreditByUserId(String userId) {
        List<Credit> list = creditMapper.getTotalCreditByUserId(userId);
        CreditList creditList = new CreditList(list);
        Integer totalCredit = creditList.getTotalNum();
        for (Credit credit : creditList.getExpiredList())
            creditMapper.deleteCreditCopyByCreditId(credit.getCreditId());
        return totalCredit;
    }
    @Override
    public List<Credit> getAvailableCreditByUserId(String userId) {
        List<Credit> list = creditMapper.getTotalCreditByUserId(userId);
        List<Credit> returnlist = new ArrayList<>();
        //将 list 中所有 expierdTime 小于当前时间的积分删除
        for (Credit credit : list) {
            if (CommonUtil.compareDate(credit.getExpiredTime(),
                CommonUtil.getCurrentDate1()) == 1) {
                returnlist.add(credit);
            } else {
                creditMapper.deleteCreditCopyByCreditId(credit.getCreditId());
            }
        }
        return returnlist;
    }
    @Override
    public List<Credit> getCreditByUserId(String userId) {
        return creditMapper.getCreditByUserId(userId);
    }
    @Override
    public List<Credit> getCreditByUserIdAndChannelType(String userId, int channelType) {
        return creditMapper.getCreditByUserIdAndChannelType(userId, channelType);
    }
    @Override
    public int insertCredit(Credit credit) {
        credit.setCreateTime(CommonUtil.getCurrentDate1());
        if (credit.getNum() >= 0) {
            credit.setExpiredTime(CommonUtil.getCurrentDate2());
            creditMapper.insertCreditCopy(credit);
        } else {
            Integer left = -credit.getNum();
            List<Credit> list = creditMapper.getTotalCreditByUserId(credit.getUserId());
            CreditList creditList = new CreditList(list);
            Credit UpdateCredit = creditList.getUpdatedCredit(left);
            System.out.println(UpdateCredit.getCreditId());
            System.out.println(UpdateCredit.getNum());
            creditMapper.updateCreditCopyByCreditId(UpdateCredit.getCreditId(),UpdateCredit.getNum());
            for (Credit credit2 : creditList.getDeletedList()) {
                creditMapper.deleteCreditCopyByCreditId(credit2.getCreditId());
            }
        }
        return creditMapper.insertCredit(credit);
    }
```

Repository层

```java
import com.neusoft.elmboot.po.Credit;
import org.apache.ibatis.annotations.*;
import java.util.List;
@Mapper
public interface CreditMapper{
    //get total credit by userId and not deleted
    @Select("select * from credit_copy where userId=#{userId} and deleted=0")
    public List<Credit> getTotalCreditByUserId(String userId);

    //get credit by userId
    @Select("select * from credit where userId=#{userId}")
    public List<Credit> getCreditByUserId(String userId);

    //get credit by userId and channelType
    @Select("select * from credit where userId=#{userId} and channelType=#{channelType}")
    public List<Credit> getCreditByUserIdAndChannelType(String userId, int channelType);

    //insert credit
    @Insert("insert into credit(userId, num, channelType, createTime,expiredTime) values(#{userId}, #{num}, #{channelType}, #{createTime},#{expiredTime})")
    @Options(useGeneratedKeys = true, keyProperty = "creditId", keyColumn = "creditId")
    public int insertCredit(Credit credit);

    @Insert("insert into credit_copy(userId, num, channelType,createTime,expiredTime) values(#{userId}, #{num}, #{channelType},#{createTime},#{expiredTime})")
    @Options(useGeneratedKeys = true, keyProperty = "creditId", keyColumn ="creditId")
    public int insertCreditCopy(Credit credit);

    //update credit_copy deleted=1 by creditId
    @Update("update credit_copy set deleted=1 where creditId=#{creditId}")
    public int deleteCreditCopyByCreditId(int creditId);
    
    //update credit_copy set num=leftnum by creditId
    @Update("update credit_copy set num=#{leftNum} where creditId=#{creditId}")
    public int updateCreditCopyByCreditId(@Param("creditId") int creditId,
    @Param("leftNum") int leftNum);
}
```

# 第六章 积分系统的的测试文档

使用 apifox 对项目接口进行测试。

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c4c5724a-2d45-4afb-afb3-6e73c2b1c57a/10a1b41f40b035f1a5bb7fef456446abe18a8acfe24d2cce2a63b7096bd9c115.jpg)

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c4c5724a-2d45-4afb-afb3-6e73c2b1c57a/e926ad5494a37fa67111e0657a3f928fb5fd99196284f56daec005e12268212e.jpg)

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c4c5724a-2d45-4afb-afb3-6e73c2b1c57a/53fb6c5017b16241edb386e0b72700a9044a29877ef2b8f617da242c81bc5e6a.jpg)

![](https://cdn-mineru.openxlab.org.cn/result/2025-10-28/c4c5724a-2d45-4afb-afb3-6e73c2b1c57a/5741e48d97f0ac2ae2796cee8dd71d67c5240098b7f61cbb86a5165123918fb2.jpg)