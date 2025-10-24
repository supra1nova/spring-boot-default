# Getting Started

#### 1. Initialize from demo-init

#### 2. Setup package structure for Member

```
package bbs - controller - MemberController
            - model      - MemberDto
            - service    - MemberService
                         - MemberMapper
```

#### 3. CRUD Member

* list
* add
* view
* update
* delete

#### 4-1. Add sign in feature

* login

#### 4-2. Add authenticate feature on controller

* Check isLogin logic on controller

#### 4-3. Add sign out feature

* logout

#### 4-4. Refactor sign in logic

* refactor sign in logic, using interceptor

```
interface HandlerInterceptor

- preHandle : called before the execution of the actual handler
- postHandle : called after the handler is executed
- afterCompletion : called after the complete request is finished and the view is generated
```

### 5. Encrypt Password

#### 5-1. Configure Spring Security

* add dependency
    * spring-boot-starter-security
* set security configuration

```
HttpSecurity

- formLogin
- csrf
- cors
```

#### 5-2. Set PasswordEncoder

* register BCryptPasswordEncoder bean
* encrypt Member's password

#### 5-3. Refactor PasswordEncoder application

* move password encoding logic to model
