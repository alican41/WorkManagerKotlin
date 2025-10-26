package com.alica.workmanagerkotlin

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class RefreshDatabase(val context: Context, workerParams: WorkerParameters) : Worker(context,
    workerParams
) {


    override fun doWork(): Result {

        val getData = inputData
        val myNumber = getData.getInt("intKey",0)
        refrehDatabase(myNumber)
        return Result.success()
    }

    private fun refrehDatabase(myNumber : Int){
        val sharedPreferences = context.getSharedPreferences("com.alica.workmanagerkotlin", Context.MODE_PRIVATE)
        var mySavedNumber = sharedPreferences.getInt("myNumber",0)
        mySavedNumber += myNumber
        println(mySavedNumber)
        sharedPreferences.edit().putInt("myNumber",mySavedNumber).apply()
    }

}