package com.yq.shop.utils.valid.group;

import javax.validation.GroupSequence;

@GroupSequence(value = {
        SelectGroup.ValidateSequence.Validate1.class,
        SelectGroup.ValidateSequence.Validate2.class,
        SelectGroup.ValidateSequence.Validate3.class,
        SelectGroup.ValidateSequence.Validate4.class,
        SelectGroup.ValidateSequence.Default.class,})
public interface SelectGroup {
    /**
     * 校验顺序
     * <p>校验类别
     *     com.yq.shop.controller.DepartmentController - selectBaseInfo(DepartmentDto d)
     *     com.yq.shop.controller.DepartmentController - selectUserDepartment(UserDepartment u)
     * </p>
     */
    interface ValidateSequence {
        interface Validate1 {
        }

        interface Validate2 {
        }

        interface Validate3 {
        }

        interface Validate4 {
        }

        interface Default {
        }
    }

    /**
     *<P>检验类别：
     *    com.yq.shop.controller.DepartmentController - selectSonDepartInfo(DepartmentDto d)
     *    com.yq.shop.controller.DepartmentController -selectUserPosition(UserDepartment u)
     * </P>
     */
    @GroupSequence(value = {
            SelectGroup.infoValid1.Sequence.Validate1.class,
            SelectGroup.infoValid1.Sequence.Validate2.class,
            SelectGroup.infoValid1.Sequence.Validate3.class,
            SelectGroup.infoValid1.Sequence.Validate4.class,
            SelectGroup.infoValid1.Sequence.Default.class,
    })
    interface infoValid1 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *<p>检验类别：
     *      com.yq.shop.controller.DepartmentController - selectSonPeopleInfo(DepartmentDto d)
     *</p>
     */
    @GroupSequence(value = {
            SelectGroup.infoValid2.Sequence.Validate1.class,
            SelectGroup.infoValid2.Sequence.Validate2.class,
            SelectGroup.infoValid2.Sequence.Validate3.class,
            SelectGroup.infoValid2.Sequence.Validate4.class,
            SelectGroup.infoValid2.Sequence.Default.class,
    })
    interface infoValid2 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            SelectGroup.infoValid3.Sequence.Validate1.class,
            SelectGroup.infoValid3.Sequence.Validate2.class,
            SelectGroup.infoValid3.Sequence.Validate3.class,
            SelectGroup.infoValid3.Sequence.Validate4.class,
            SelectGroup.infoValid3.Sequence.Default.class,
    })
    interface infoValid3 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            SelectGroup.infoValid4.Sequence.Validate1.class,
            SelectGroup.infoValid4.Sequence.Validate2.class,
            SelectGroup.infoValid4.Sequence.Validate3.class,
            SelectGroup.infoValid4.Sequence.Validate4.class,
            SelectGroup.infoValid4.Sequence.Default.class,
    })
    interface infoValid4 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }

            interface Validate4 {
            }

            interface Default {
            }
        }
    }
}
