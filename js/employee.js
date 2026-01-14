// const employee={
//     [
//         {
//             id:"1",
//             name:"sabbir",
//             dept:"Hr",
//             sal:"20000"

//         },
//         {
//             id:"2",
//             name:"sabbir",
//             dept:"Dev",
//             sal:"20000"

//         },
//         {
//             id:"3",
//             name:"sabbir",
//             dept:"Fin",
//             sal:"20000"

//         },
//         {
//             id:"4",
//             name:"sabbir",
//             dept:"Dev",
//             sal:"20000"

//         },{
//             id:"5",
//             name:"sabbir",
//             dept:"Hr",
//             sal:"20000"

//         },{
//             id:"6",
//             name:"sabbir",
//             dept:"Fin",
//             sal:"20000"

//         },{
//             id:"7",
//             name:"sabbir",
//             dept:"Dev",
//             sal:"20000"

//         },{
//             id:"8",
//             name:"sabbir",
//             dept:"Hr",
//             sal:"20000"

//         },{
//             id:"9",
//             name:"sabbir",
//             dept:"Dev",
//             sal:"20000"

//         },
//     ]
// }
const employee1 = [
  {
    id: "1",
    name: "sabbir",
    dept: "Hr",
    sal: "20000",
  },
  {
    id: "2",
    name: "sabbir",
    dept: "Dev",
    sal: "20000",
  },
  {
    id: "3",
    name: "sabbir",
    dept: "Fin",
    sal: "20000",
  },
  {
    id: "4",
    name: "sabbir",
    dept: "Dev",
    sal: "20000",
  },
  {
    id: "5",
    name: "sabbir",
    dept: "Hr",
    sal: "20000",
  },
  {
    id: "6",
    name: "sabbir",
    dept: "Fin",
    sal: "20000",
  },
  {
    id: "7",
    name: "sabbir",
    dept: "Dev",
    sal: "20000",
  },
  {
    id: "8",
    name: "sabbir",
    dept: "Hr",
    sal: "20000",
  },
  {
    id: "9",
    name: "sabbir",
    dept: "Dev",
    sal: "20000",
  },
];

const salOfEmployee = employee1.reduce((acc, value) => {
  if (value.dept === "Dev") {
    return acc + parseInt(value.sal);
  }
  return acc;
}, 0);
console.log(salOfEmployee);

// const sumOfsal = employee1.map((val) => {
//   if (val.dept === "Dev") {
//     return val.sal;
//   }
// });
// console.log(sumOfsal);
