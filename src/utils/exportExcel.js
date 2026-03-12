import * as XLSX from "xlsx";
import { saveAs } from "file-saver";

export const exportExpensesToExcel = (expenses) => {

  const formattedData = expenses.map(e => ({
    Title: e.title,
    Category: e.categoryName,
    Amount: e.amount,
    Date: e.date
  }));

  const worksheet = XLSX.utils.json_to_sheet(formattedData);
  const workbook = XLSX.utils.book_new();

  XLSX.utils.book_append_sheet(workbook, worksheet, "Expenses");

  const excelBuffer = XLSX.write(workbook, {
    bookType: "xlsx",
    type: "array"
  });

  const data = new Blob([excelBuffer], { type: "application/octet-stream" });

  saveAs(data, "expenses-report.xlsx");
};